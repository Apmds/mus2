import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Set;

import org.antlr.v4.runtime.ParserRuleContext;
import org.antlr.v4.runtime.tree.ParseTreeProperty;
import org.antlr.v4.runtime.tree.TerminalNode;

import error.ErrorHandling;
import member.*;
import org.stringtemplate.v4.ST;
import symbol.*;
import type.*;

@SuppressWarnings("CheckReturnValue")
public class Analyzer extends mus2ParserBaseVisitor<Boolean> {

   // Types
   private Type stringType = new StringType();
   private Type sceneType = new SceneType();
   private Type integerType = new IntegerType();
   private Type realType = new RealType();
   private Type angleType = new AngleType();
   private Type booleanType = new BooleanType();
   private Type pointType = new PointType();
   private Type poseType = new PoseType();
   private Type targetType = new TargetType();
   private Type beaconType = new BeaconType();
   private Type wallType = new WallType();
   private Type listType = new ListType();

   // Tabela com o casting correto
   private Map<Type, Set<Type>> castingTable = new HashMap<>();
   public Analyzer() {
      super();
      castingTable.put(stringType, Set.of(integerType, realType, angleType, pointType, poseType));
      castingTable.put(sceneType, Set.of(stringType));
      castingTable.put(integerType, Set.of(realType, angleType, stringType));
      castingTable.put(realType, Set.of(angleType, integerType, stringType));
      castingTable.put(angleType, Set.of(realType, integerType, stringType));
      castingTable.put(booleanType, Set.of(stringType));
      castingTable.put(pointType, Set.of(stringType));
      castingTable.put(poseType, Set.of(stringType));
      castingTable.put(targetType, Set.of(stringType));
      castingTable.put(beaconType, Set.of(stringType));
      castingTable.put(wallType, Set.of(stringType));
      castingTable.put(listType, Set.of(stringType));
   }

   // Members
   private Member xMember = new XMember();
   private Member yMember = new YMember();
   private Member hMember = new HMember();
   private Member positionMember = new PositionMember();
   private Member idMember = new IdMember();
   private Member wallsMember = new WallsMember();
   private Member cornersMember = new CornersMember();
   private Member beaconsMember = new BeaconsMember();
   private Member targetsMember = new TargetsMember();
   private Member spotsMember = new SpotsMember();
   private Member radiusMember = new RadiusMember();
   private Member heightMember = new HeightMember();

   private SymbolTable symbolTable = new SymbolTable();
   private ParseTreeProperty<Type> type = new ParseTreeProperty<>();
   private ParseTreeProperty<Member> member = new ParseTreeProperty<>();

   private ParseTreeProperty<InputSymbol<?>> inputSymbol = new ParseTreeProperty<>();  // Usado para obter os inputs de um behavior
   private BehaviorSymbol<?> currentCalledBehavior;   // Comportamento que está a ser chamado atualmente (usado em connectCall e runCall)
   private BehaviorSymbol<?> currentCreatedBehavior;   // Comportamento que está a ser definido atualmente (usado em behaviorBlock e inputDef)
   private Symbol<?> currentCreatedIdentifier;   // Identificador que está a ser definido atualmente (usado em dec e varDec)

   @Override public Boolean visitMain(mus2Parser.MainContext ctx) {
      // Criar comportamento "connect" predefinido
      BehaviorSymbol<?> connectSymbol = new BehaviorSymbol<>("connect");
      connectSymbol.addInput(new InputSymbol<>("name", stringType));
      
      InputSymbol<?> hostSymbol = new InputSymbol<>("host", stringType);
      hostSymbol.setPredefined(true);
      connectSymbol.addInput(hostSymbol);
      
      InputSymbol<?> portSymbol = new InputSymbol<>("port", integerType);
      portSymbol.setPredefined(true);
      connectSymbol.addInput(portSymbol);
      symbolTable.put("connect", connectSymbol);

      boolean res = true;
      for (mus2Parser.CommandContext command : ctx.command()) {
         boolean result = visit(command);
         res = res && result;
      }
      return res;
   }

   @Override public Boolean visitCommand(mus2Parser.CommandContext ctx) {
      return visit(ctx.commandType());
   }

   @Override public Boolean visitCommandType(mus2Parser.CommandTypeContext ctx) {
      return visit(ctx.getChild(0));
   }

   @Override public Boolean visitAgentBlock(mus2Parser.AgentBlockContext ctx) {
      if (symbolTable.containsIdFull("agent")) { // Comportamento já definido
         ErrorHandling.printError(ctx, "Agent behavior already defined!");
         return false;
      }
      BehaviorSymbol<?> behaviorSymbol = new BehaviorSymbol<>("agent");
      symbolTable.put("agent", behaviorSymbol);
      currentCreatedBehavior = behaviorSymbol;  // Definir comportamento em criação
      
      // Usar um novo contexto no corpo do comportamento
      symbolTableDown();
      boolean res = visit(ctx.body());
      // Sair do contexto do comportamento
      symbolTableUp();
      
      return res;
   }

   @Override public Boolean visitBehaviorBlock(mus2Parser.BehaviorBlockContext ctx) {
      String id = ctx.NAME().getText();
      if (symbolTable.containsIdFull(id)) { // Comportamento já definido
         ErrorHandling.printError(ctx, "\"" + id + "\" behavior already defined!");
         return false;
      }

      BehaviorSymbol<?> behaviorSymbol = new BehaviorSymbol<>(id);
      symbolTable.put(id, behaviorSymbol);
      currentCreatedBehavior = behaviorSymbol;  // Definir comportamento em criação
      
      // Usar um novo contexto no corpo do comportamento
      symbolTableDown();
      boolean res = true;
      for (mus2Parser.InputDefContext inputDef : ctx.inputDef()) {
         res = res && visit(inputDef);
      }
      if ( ctx.outputDef() != null ){
         res = res && visit(ctx.outputDef());
      }
      
      res = res && visit(ctx.body());

      if ( behaviorSymbol.output() != null ){
         res = res && behaviorSymbol.output().valueDefined();
      }

      // Sair do contexto do comportamento
      symbolTableUp();

      return res;
   }

	@Override public Boolean visitBody(mus2Parser.BodyContext ctx) {
      
      boolean res = true;
      for (mus2Parser.BodyContentContext bodyContent : ctx.bodyContent()) {   // Visitar todos os conteúdos
         boolean result = visit(bodyContent);

         res = res && result;
      }

      return res;
   }

	@Override public Boolean visitBodyContent(mus2Parser.BodyContentContext ctx) {
      return visit(ctx.getChild(0));   // Apenas visitar o conteúdo em si
   }

   @Override public Boolean visitBodyLine(mus2Parser.BodyLineContext ctx) {
      return visit(ctx.getChild(0));      // Visitar a linha
   }

	@Override public Boolean visitMoveCall(mus2Parser.MoveCallContext ctx) {
      // Visitar todos os moveContent
      boolean res = true;
      for (mus2Parser.MoveContentContext moveContent : ctx.moveContent()) {
         res = res && visit(moveContent);
      }

      return res;   
   }

	@Override public Boolean visitMoveContent(mus2Parser.MoveContentContext ctx) {
      return visit(ctx.getChild(0));   // Visitar o content em si
   }

   @Override public Boolean visitTwistCall(mus2Parser.TwistCallContext ctx) {
      // Visit the expression
      if (!visit(ctx.expr())) {
         return false;
      }
      // Get expression type
      Type exprType = type.get(ctx.expr());
      // Validate if type is compatible (expects number)
      if (!(exprType.name().equals("integer") ||
            exprType.name().equals("real") ||
            exprType.name().equals("angle"))) {
         ErrorHandling.printError(ctx, "twist expects a numeric expression (integer, real or angle), got " + exprType.name());
         return false;
      }
      return true;
   }

   @Override public Boolean visitConnectCall(mus2Parser.ConnectCallContext ctx) {
      // Comportamento atual hardcoded
      currentCalledBehavior = (BehaviorSymbol<?>) symbolTable.getSymbol("connect");

      if (ctx.withCall() != null ) {
         return visit(ctx.withCall());
      }

      return true;
   }

	@Override public Boolean visitDec(mus2Parser.DecContext ctx) {
      boolean isConst = ctx.CONST() != null;

      // Verificar se já foi declarado nexte contexto
      String id = ctx.NAME().getText();
      if (symbolTable.containsIdHere(id)) {
         ErrorHandling.printError(ctx, String.format("identifier %s was already defined!", id));
         return false;
      }

      // Obter tipo
      visit(ctx.dataType());
      Type dataType = type.get(ctx.dataType());

      // Adicionar simbolo à tabela
      Symbol<?> symbol;
      if (isConst) {
         symbol = new ConstantSymbol<>(id, dataType);
      } else {
         symbol = new VariableSymbol<>(id, dataType);
      }
      symbolTable.put(id, symbol);
      currentCreatedIdentifier = symbol;

      return true;
   }

   @Override public Boolean visitVarDec(mus2Parser.VarDecContext ctx) {
      boolean res = visit(ctx.dec());

      // Se for só declaração, não fazer mais nada
      if (ctx.EQUALS() == null) {
         return res;
      }
      
      currentCreatedIdentifier.setValueDefined(true);

      // Obter tipo do valor
      Type valType;
      if (!visit(ctx.expr())) {
            return false;
      }
      valType = type.get(ctx.expr());

      // Verificar se tipos são compatíveis
      Type varType = currentCreatedIdentifier.type(); // Tipo da variável

      if (!valType.subtype(varType)) {
         ErrorHandling.printError(ctx, String.format("Cannot assign value of type \"%s\" to variable with type \"%s\"!", valType.name(), varType.name()));
         return false;
      }

      return res;
   }

   @Override public Boolean visitVarAgn(mus2Parser.VarAgnContext ctx) {
      // Verificar se nunca foi declarado
      String id = ctx.NAME().getText();
      if (!symbolTable.containsIdFull(id)) {
         ErrorHandling.printError(ctx, id + " was never declared!");
         return false;
      }

      Symbol<?> symbol = symbolTable.getSymbol(id);
      // Se é uma constante, verificar que não está a ser definida duas vezes
      if (symbol instanceof ConstantSymbol && symbol.valueDefined()) {
         ErrorHandling.printError(ctx, "Can't change value of constant (" + id + ")!");
         return false;
      }
      symbol.setValueDefined(true);

      // Obter tipo do valor
      Type valType;
      if (!visit(ctx.expr())) {
            return false;
      }
      valType = type.get(ctx.expr());

      // Verificar se tipos são compatíveis
      Type varType = symbolTable.getSymbol(id).type(); // Tipo da variável

      if (!valType.subtype(varType)) {
         ErrorHandling.printError(ctx, String.format("Cannot assign value of type \"%s\" to variable with type \"%s\"!", valType.name(), varType.name()));
         return false;
      }

      return true;
   }

   @Override public Boolean visitWaitCall(mus2Parser.WaitCallContext ctx) {
      // Visitar a expressão
      if (!visit(ctx.expr())) {
         return false;
      }
      // Se a expressão for uma variável, o visitExprName() tratará de ir buscar o seu tipo à tabela de símbolos (acho)

      // Obter o tipo da expressão
      Type exprType = type.get(ctx.expr());

      // Validar se o tipo é compatível (espera-se número)
      if (!(exprType.name().equals("integer") ||
            exprType.name().equals("real") ||
            exprType.name().equals("angle"))) {
         ErrorHandling.printError(ctx, "wait expects a numeric expression (integer, real or angle), got " + exprType.name());
         return false;
      }

      return true;
   }

   // Verificar se led já estava ligado?
	@Override public Boolean visitTurnLedOn(mus2Parser.TurnLedOnContext ctx) {
      return true;
   }
	
   // Verificar se led já estava desligado?
	@Override public Boolean visitTurnLedOff(mus2Parser.TurnLedOffContext ctx) {
      return true;
   }

	@Override public Boolean visitLedSense(mus2Parser.LedSenseContext ctx) {
      type.put(ctx, booleanType); // Expressão booleana
      return true;
   }

   @Override public Boolean visitWithCall(mus2Parser.WithCallContext ctx) {
      boolean res = true;

      for (InputSymbol<?> symbol : currentCalledBehavior.inputs()) {
         symbol.setValueDefined(false);
      }

      if (ctx.argument().size() < currentCalledBehavior.numberOfNecessaryInputs()) {
         ErrorHandling.printError(ctx, String.format("In \"%s\" call: %s arguments were given, when at least %s were expected!", currentCalledBehavior.name(), ctx.argument().size(), currentCalledBehavior.numberOfNecessaryInputs()));
         res = false;
      }

      for (mus2Parser.ArgumentContext argumentContext : ctx.argument()) {
         // Obter símbolo associado ao argumento
         visit(argumentContext);
         InputSymbol<?> symbol = inputSymbol.get(argumentContext);
         
         boolean inputDefinedCorrectly = false;
         for (InputSymbol<?> sym : currentCalledBehavior.inputs()) {
            // Se o símbolo é um dos sĩmbolos do comportamento, verificar se é a primeira vez que foi definido
            if (sym.name().equals(symbol.name())) {
               if (sym.valueDefined()) {
                  ErrorHandling.printError(ctx, String.format("In \"%s\" call: \"%s\" was already defined!", currentCalledBehavior.name(), symbol.name()));
                  res = false;
               } else if (!symbol.type().subtype(sym.type())) {
                  ErrorHandling.printError(ctx, String.format("In \"%s\" call: \"%s\" and \"%s\" are incompatible!", currentCalledBehavior.name(), symbol.type().name(), sym.type().name()));
                  res = false;
               } else {
                  sym.setValueDefined(true);
                  inputDefinedCorrectly = true;
               }
            }
         }
         if (!inputDefinedCorrectly) {
            ErrorHandling.printError(ctx, String.format("In \"%s\" call: input \"%s\" does not exist for this behavior!", currentCalledBehavior.name(), symbol.name()));
            res = false;
         }
      }

      for (InputSymbol<?> symbol : currentCalledBehavior.inputs()) {
         if (!symbol.valueDefined() && !symbol.predefined()) {
            ErrorHandling.printError(ctx, String.format("In \"%s\" call: input \"%s\" was not defined!", currentCalledBehavior.name(), symbol.name()));
            res = false;
         }
      }
      
      return res;
   }

   @Override public Boolean visitRotateCall(mus2Parser.RotateCallContext ctx) {
      // Visitar a expressão que vem após o AT
      if (!visit(ctx.expr())) {
         return false;
      }
   
      Type exprType = type.get(ctx.expr());
   
      // Valida se é do tipo esperado (numérico)
      if (!(exprType.name().equals("integer") ||
            exprType.name().equals("real") ||
            exprType.name().equals("angle"))) {
            ErrorHandling.printError(ctx, "rotate expects a numeric expression (integer, real or angle), got " + exprType.name());
            return false;
      }
   
      // Nota: não precisamos verificar LEFT/RIGHT, são apenas modificadores sintáticos
      return true;
   }

   @Override public Boolean visitSpeedCall(mus2Parser.SpeedCallContext ctx) {
      // Visitar a expressão
      if (!visit(ctx.expr())) {
        return false;
      }
      // Se a expressão for uma variável, o visitExprName() tratará de ir buscar o seu tipo à tabela de símbolos (acho)

      Type exprType = type.get(ctx.expr());

      // Espera-se um tipo numérico: integer, real ou angle
      if (!(exprType.name().equals("integer") ||
            exprType.name().equals("real") ||
            exprType.name().equals("angle"))) {
         ErrorHandling.printError(ctx, "speed expects a numeric expression (integer, real or angle), got " + exprType.name());
         return false;
      }

      return true;
   }

   @Override public Boolean visitCompassCall(mus2Parser.CompassCallContext ctx) {
      type.put(ctx, angleType); // Devolver ângulo (min 6.1)
      return true;
   }

   @Override public Boolean visitStopCall(mus2Parser.StopCallContext ctx) {
      // stop não tem argumentos → está sempre certo
      return true;
   }

   @Override public Boolean visitOutputDef(mus2Parser.OutputDefContext ctx) {
      if (currentCreatedBehavior.name().equals("agent")) {
         ErrorHandling.printError(ctx, "Outputs cannot be defined in the \"agent\" behavior!");
         return false;
      }

      visit(ctx.dataType());
      Type dataType = type.get(ctx.dataType());

      // Se há valor definido, testar se há compatibilidade
      if (ctx.expr() != null) {
         if (!visit(ctx.expr())) { return false; }

         if (!type.get(ctx.expr()).subtype(dataType)) {
            ErrorHandling.printError(ctx, String.format("Incompatible types \"%s\" and \"%s\".", type.get(ctx.expr()), dataType));
            return false;
         }
      }

      // Criar e adicionar symbol à tabela e à definição do comportamento atual
      String name = ctx.NAME().getText();
      OutputSymbol<?> symbol = new OutputSymbol<>(name, dataType);
      symbolTable.put(name, symbol);
      currentCreatedBehavior.setOutput(symbol);

      // Input já tem valor pré-definido
      if (ctx.expr() != null) {
         symbol.setValueDefined(true);
      }

      return true;

   }

   @Override public Boolean visitInputDef(mus2Parser.InputDefContext ctx) {
      // Verificar se input está a ser definido no agent
      if (currentCreatedBehavior.name().equals("agent")) {
         ErrorHandling.printError(ctx, "Inputs cannot be defined in the \"agent\" behavior!");
         return false;
      }

      // Verificar se input já existe na tabela de simbolos (verifica tmb se já foi definido antes como input)
      String name = ctx.NAME().getText();
      if (symbolTable.containsIdHere(name)) {
         ErrorHandling.printError(ctx, "\"" + name + "\" was already defined!");
         return false;
      }

      visit(ctx.dataType());
      Type dataType = type.get(ctx.dataType());

      // Se há valor definido, testar se há compatibilidade
      if (ctx.expr() != null) {
         if (!visit(ctx.expr())) { return false; }

         if (!type.get(ctx.expr()).subtype(dataType)) {
            ErrorHandling.printError(ctx, String.format("Incompatible types \"%s\" and \"%s\".", type.get(ctx.expr()), dataType));
            return false;
         }
      }

      // Criar e adicionar symbol à tabela e à definição do comportamento atual
      InputSymbol<?> symbol = new InputSymbol<>(name, dataType);
      symbolTable.put(name, symbol);
      currentCreatedBehavior.addInput(symbol);
      
      // Input já tem valor pré-definido
      if (ctx.expr() != null) {
         symbol.setValueDefined(true);
         symbol.setPredefined(true);
      }
      
      return true;
   }

	@Override public Boolean visitBeaconSense(mus2Parser.BeaconSenseContext ctx) {
      if (!visit(ctx.expr())) {
         return false;
      }
      
      // expr tem que ser inteira
      if (type.get(ctx.expr()) != integerType) {
         ErrorHandling.printError(ctx, String.format("beacon <number> sense expects a value of %s type, instead got %s", integerType, type.get(ctx.expr())));
         return false;
      }

      type.put(ctx, angleType); // Devolver ângulo (min 6.1)
      return true;
   }
	
	@Override public Boolean visitBeaconCount(mus2Parser.BeaconCountContext ctx) {
      type.put(ctx, integerType);
      return true;
   }

   @Override public Boolean visitMusValue(mus2Parser.MusValueContext ctx) {
      if (!visit(ctx.getChild(0))) {
         return false;
      }

      // Tipo é o mesmo da call
      type.put(ctx, type.get(ctx.getChild(0)));
      return true;
   }

	@Override public Boolean visitPointVar(mus2Parser.PointVarContext ctx) {
      // Verificar se foi definido
      String id = ctx.NAME().getText();
      if (!idDefined(ctx, id, true)) {
         return false;
      }
      
      // Verificar se tem tipo esperado
      Symbol<?> symbol = symbolTable.getSymbol(id);
      if (symbolTable.getSymbol(id).type() != pointType) {
         ErrorHandling.printError(ctx, String.format("Identifier \"%s\" should have \"point\" type here, got %s", id, symbol.type()));
         return false;
      }
      
      /*
      // Verificar se tem valor definido
      if (!symbol.valueDefined()) {
         ErrorHandling.printError(ctx, String.format("Identifier \"%s\" has no value defined!", id));
         return false;
      }
      */
      
      type.put(ctx, symbolTable.getSymbol(id).type());
      return true;
   }
	
	@Override public Boolean visitPointFromMemberAccess(mus2Parser.PointFromMemberAccessContext ctx) {
      if (!visit(ctx.memberAccess())) {
         return false;
      }
      
      type.put(ctx, type.get(ctx.memberAccess()));
      return true;
   }
	
	@Override public Boolean visitPointFromExpr(mus2Parser.PointFromExprContext ctx) {
      if (!visit(ctx.expr(0))) {
         return false;
      }
      if (!visit(ctx.expr(1))) {
         return false;
      }

      // Validar tipos das expressões
      Type typeX = type.get(ctx.expr(0));
      Type typeY = type.get(ctx.expr(1));

      if (!typeX.subtype(realType)) {
         ErrorHandling.printError(ctx, String.format("\"x\" component of point must have \"real\" type, got %s", typeX));
         return false;
      }
      if (!typeY.subtype(realType)) {
         ErrorHandling.printError(ctx, String.format("\"y\" component of point must have \"real\" type, got %s", typeY));
         return false;
      }

      type.put(ctx, pointType);
      return true;
   }
	
	@Override public Boolean visitPointGps(mus2Parser.PointGpsContext ctx) {
      if (!visit(ctx.gpsCall())) { // Nunca acontece
         return false;
      }
      
      type.put(ctx, pointType);
      return true;
   }
	
	@Override public Boolean visitPoseVar(mus2Parser.PoseVarContext ctx) {
      // Verificar se foi definido
      String id = ctx.NAME().getText();
      if (!idDefined(ctx, id, true)) {
         return false;
      }

      // Verificar se tem tipo esperado
      Symbol<?> symbol = symbolTable.getSymbol(id);
      if (symbolTable.getSymbol(id).type() != poseType) {
         ErrorHandling.printError(ctx, String.format("Identifier \"%s\" should have \"pose\" type here, got %s", id, symbol.type()));
         return false;
      }

      type.put(ctx, symbolTable.getSymbol(id).type());
      return true;
   }
	
	@Override public Boolean visitPoseFromMemberAccess(mus2Parser.PoseFromMemberAccessContext ctx) {
      if (!visit(ctx.memberAccess())) {
         return false;
      }
      
      type.put(ctx, type.get(ctx.memberAccess()));
      return true;
   }
   
	@Override public Boolean visitPoseFromExpr(mus2Parser.PoseFromExprContext ctx) {
      if (!visit(ctx.expr(0))) {
         return false;
      }
      if (!visit(ctx.expr(1))) {
         return false;
      }
      if (!visit(ctx.expr(2))) {
         return false;
      }

      // Validar tipos das expressões
      Type typeX = type.get(ctx.expr(0));
      Type typeY = type.get(ctx.expr(1));
      Type typeH = type.get(ctx.expr(2));

      if (!typeX.subtype(realType)) {
         ErrorHandling.printError(ctx, String.format("\"x\" component of point must have \"real\" type, got %s", typeX));
         return false;
      }
      if (!typeY.subtype(realType)) {
         ErrorHandling.printError(ctx, String.format("\"y\" component of point must have \"real\" type, got %s", typeY));
         return false;
      }
      if (!typeH.subtype(realType)) {
         ErrorHandling.printError(ctx, String.format("\"h\" component of point must have \"real\" type, got %s", typeH));
         return false;
      }

      type.put(ctx, poseType);
      return true;
   }

	@Override public Boolean visitPointDistance(mus2Parser.PointDistanceContext ctx) {
      boolean ok = true;
      for (mus2Parser.PointContext p : ctx.point()) {
         ok &= visit(p);
      }
      if (!ok) return false;          // já houve erro nalgum literal/expr-point

      // 2. Verificar tipos
      Type t1 = type.get(ctx.point(0));
      Type t2 = type.get(ctx.point(1));

      if (!t1.equals(pointType) || !t2.equals(pointType)) {
         ErrorHandling.printError(ctx,
               "<-> expects two points, got " + t1.name() + " and " + t2.name());
         return false;
      }

      // 3. Resultado é um número real (distância)
      type.put(ctx, realType);
      return true;
   }

	@Override public Boolean visitNumExprCast(mus2Parser.NumExprCastContext ctx) {
      if (!visit(ctx.dataType()) || !visit(ctx.expr()))
        return false;

      Type castType  = type.get(ctx.dataType());   // tipo para onde queremos converter
      Type valueType = type.get(ctx.expr());       // tipo actual da expressão
      
      if (!isCastableTo(valueType, castType)) {
         ErrorHandling.printError(ctx, String.format("Cannot cast from \"%s\" to \"%s\".", valueType, castType));
         return false;
      }

      // Definir tipo da expressão
      type.put(ctx, castType);
      return true;
   }

	@Override public Boolean visitNumExprBool(mus2Parser.NumExprBoolContext ctx) {
      type.put(ctx, booleanType);
      return true;
   }
	
	@Override public Boolean visitNumExprParenthesis(mus2Parser.NumExprParenthesisContext ctx) {
      if (!visit(ctx.expr())) {
         return false;
      }

      type.put(ctx, type.get(ctx.expr()));
      return true;
   }
   
	@Override public Boolean visitExprListElement(mus2Parser.ExprListElementContext ctx) {
      mus2Parser.ExprContext listExpr = ctx.expr(0);     // Expressão da lista
      mus2Parser.ExprContext accessExpr = ctx.expr(1);   // Expressão do indice do elemento na lista
      if (!visit(listExpr)) {return false;}
      if (!visit(accessExpr)) {return false;}

      if (!(type.get(listExpr).equals(listType))) {
         ErrorHandling.printError(ctx, String.format("Can only access elements of list type, got %s.", type.get(listExpr)));
         return false;
      }
      ListType listExprType = (ListType) type.get(listExpr);

      if (!type.get(accessExpr).subtype(integerType)) {
         ErrorHandling.printError(ctx, String.format("Only integers can be used for accessing an element in a list! (got %s)", type.get(accessExpr)));
         return false;
      }

      // Tipo é o 'of' da lista
      type.put(ctx, listExprType.getOfType());
      return true;
   }
	
	@Override public Boolean visitNumExprToDegrees(mus2Parser.NumExprToDegreesContext ctx) {
      if (!visit(ctx.expr())) {
         return false;
      }

      // Se tipo não é compatível com ângulo, está mal
      Type exprType = type.get(ctx.expr());
      if (!exprType.subtype(angleType)) {
         ErrorHandling.printError(ctx, String.format("Value with type \"%s\" cannot be converted to degrees!", exprType));
         return false;
      }

      type.put(ctx, angleType);
      return true;
   }
   
	@Override public Boolean visitPrefix(mus2Parser.PrefixContext ctx) {
      if (!visit(ctx.expr())) { return false; }
      
      // Se tipo não é compatível com real está mal
      if (!type.get(ctx.expr()).subtype(realType)) {
         ErrorHandling.printError(ctx, String.format("Cannot do prefix incrementation/decrementation on type \"%s\"", type.get(ctx.expr())));
         return false;
      }

      // Type mantêm-se em relação a expr
      type.put(ctx, type.get(ctx.expr()));
      return true;
   }
   
	@Override public Boolean visitExprText(mus2Parser.ExprTextContext ctx) {
      if (!visit(ctx.textExpr())) {
         return false;
      }
      
      type.put(ctx, type.get(ctx.textExpr())); // É sempre string, mas fica assim na mesma
      return true;
   }
	
	@Override public Boolean visitNumExprInt(mus2Parser.NumExprIntContext ctx) {
      type.put(ctx, integerType);
      return true;
   }
	
	@Override public Boolean visitLogicalOr(mus2Parser.LogicalOrContext ctx) {
      // Visitar os operandos
      if (!visit(ctx.op1)) { return false; }
      if (!visit(ctx.op2)) { return false; }
      
      if (type.get(ctx.op1) != booleanType || type.get(ctx.op2) != booleanType) {
         ErrorHandling.printError(ctx, String.format("Types \"%s\" and \"%s\" are incompatible for 'or' operation.", type.get(ctx.op1), type.get(ctx.op2)));
         return false;
      }
      
      type.put(ctx, booleanType);
      return true;
   }
   
	@Override public Boolean visitNumExprOpPoint(mus2Parser.NumExprOpPointContext ctx) {
      if (!visit(ctx.pointOperation())) { return false; }
      
      type.put(ctx, type.get(ctx.pointOperation()));
      return true;
   }
	
	@Override public Boolean visitExprCast(mus2Parser.ExprCastContext ctx) {
      if (!visit(ctx.cast())) { return false; }
      
      type.put(ctx, type.get(ctx.cast()));
      return true;
   }
   
   // TODOne: operações com pontos
   @Override public Boolean visitMultDivMod(mus2Parser.MultDivModContext ctx) {
      
      // 1. Visitar operandos e recolher tipos  
      if (!visit(ctx.op1) || !visit(ctx.op2)) return false;

      Type t1 = type.get(ctx.op1);
      Type t2 = type.get(ctx.op2);
      String op = ctx.op.getText();          // "*", "/", "%"

      
      // 2. CASOS ESPECÍFICOS ENVOLVENDO POINT                        
      
      boolean t1Point = t1.equals(pointType);
      boolean t2Point = t2.equals(pointType);

      if (t1Point || t2Point) {

         switch (op) {
               case "*":
                  // point*escalar   OU   escalar*point   (escalar = int | real)
                  if ((t1Point && isScalarForPoint(t2)) ||
                     (t2Point && isScalarForPoint(t1))) {
                     type.put(ctx, pointType);
                     return true;
                  }
                  break;    // tudo o resto é erro

               case "/":
                  // point / escalar   (esc / point NÃO permitido)
                  if (t1Point && isScalarForPoint(t2)) {
                     type.put(ctx, pointType);
                     return true;
                  }
                  break;    // ponto-ponto ou / angle : erro

               default:      // "%" ou outra combinação
                  break;
         }

         ErrorHandling.printError(ctx,
               String.format("Operação '%s' não permitida entre tipos \"%s\" e \"%s\".",
                           op, t1, t2));
         return false;
      }

      
      // 3. CASOS COM ÂNGULO (mantém a tua lógica original)           *
      
      // Dois ângulos em *, /, %  => proibido
      if (t1.equals(angleType) && t2.equals(angleType)) {
         ErrorHandling.printError(ctx,
               String.format("Operação '%s' não permitida entre dois ângulos.", op));
         return false;
      }
      // Divisor ângulo proibido
      if (op.equals("/") && t2.equals(angleType)) {
         ErrorHandling.printError(ctx,
               String.format("Não se pode dividir por um ângulo."));
         return false;
      }

      
      // 4. OPERADOR % (apenas inteiros)                              
      
      if (op.equals("%")) {
         if (!(t1.equals(integerType) && t2.equals(integerType))) {
               ErrorHandling.printError(ctx,
                  String.format("Operador '%%' apenas permitido entre inteiros."));
               return false;
         }
         type.put(ctx, integerType);
         return true;
      }

      
      // 5. OPERADORES * e / ENTRE ESCALARES                         
      
      if (!t1.subtype(realType) || !t2.subtype(realType)) {
         ErrorHandling.printError(ctx,
               String.format("Operação '%s' não permitida entre tipos \"%s\" e \"%s\".",
                           op, t1, t2));
         return false;
      }

      // Resultado: angle se multiplicar/dividir ângulo por número,
      // caso contrário real se algum operando é real, senão integer.
      Type resType = integerType;

      if (t1.equals(angleType) || t2.equals(angleType)) {
         // ângulo */ número  => ângulo
         resType = angleType;
      } else if (t1.equals(realType) || t2.equals(realType)) {
         resType = realType;
      }

      type.put(ctx, resType);
      return true;

   }
   
   @Override public Boolean visitLogicalAnd(mus2Parser.LogicalAndContext ctx) {
      // Visitar os operandos
      if (!visit(ctx.op1)) { return false; }
      if (!visit(ctx.op2)) { return false; }
      
      if (type.get(ctx.op1) != booleanType || type.get(ctx.op2) != booleanType) {
         ErrorHandling.printError(ctx, String.format("Types \"%s\" and \"%s\" are incompatible for 'and' operation.", type.get(ctx.op1), type.get(ctx.op2)));
         return false;
      }
      
      type.put(ctx, booleanType);
      return true;
   }

   @Override public Boolean visitExprLoadScene(mus2Parser.ExprLoadSceneContext ctx) {
      if (!visit(ctx.loadCall())) { return false; }
      
      type.put(ctx, sceneType);
      return true;
   }
   
   @Override public Boolean visitExprMember(mus2Parser.ExprMemberContext ctx) {
      if (!visit(ctx.memberAccess())) { return false; }
      
      type.put(ctx, type.get(ctx.memberAccess()));
      return true;
   }

   @Override public Boolean visitAtan(mus2Parser.AtanContext ctx) {
      if (!visit(ctx.expr())) { return false; }

      if (type.get(ctx.expr()) != pointType) {
         ErrorHandling.printError(ctx, String.format("\"%s\" type invalid for 'atan' operation.", type.get(ctx.expr())));
      }

      type.put(ctx, angleType);
      return true;
   }

   /*
   @Override public Boolean visitStringConcat(mus2Parser.StringConcatContext ctx) {
      // Visitar os operandos
      if (!visit(ctx.textExpr(0))) { return false; }
      if (!visit(ctx.textExpr(1))) { return false; }

      type.put(ctx, stringType);
      return true;
   }
   */

   @Override public Boolean visitUnarySign(mus2Parser.UnarySignContext ctx) {
      if (!visit(ctx.expr())) { return false; }
      
      String operation = ctx.op.getText();
      Type exprType = type.get(ctx.expr());

      if (!exprType.subtype(realType)) {
         ErrorHandling.printError(ctx, String.format("\"%s\" type invalid for unary \"%s\" operation.", exprType, operation));
         return false;
      }

      type.put(ctx, exprType);
      return true;
   }

   @Override public Boolean visitBitOr(mus2Parser.BitOrContext ctx) {
      // Visitar os operandos
      if (!visit(ctx.op1)) { return false; }
      if (!visit(ctx.op2)) { return false; }

      // Obter tipos das expressões
      String operation = ctx.op.getText();
      Type op1Type = type.get(ctx.op1);
      Type op2Type = type.get(ctx.op2);
      
      // Bitwire apenas funciona com inteiros
      if (op1Type != integerType || op2Type != integerType) {
         ErrorHandling.printError(ctx, String.format("Operation \'%s\' not permitted between types \"%s\" and \"%s\".", operation, op1Type, op2Type));
         return false;
      }

      type.put(ctx, integerType);
      return true;
   }

   // TODO: operações com pontos
   @Override
   public Boolean visitAddSub(mus2Parser.AddSubContext ctx) {
      
      // 1. Visitar operandos e obter tipos                           *
      
      if (!visit(ctx.op1) || !visit(ctx.op2)) return false;

      String operation = ctx.op.getText();   // "+" ou "-"
      Type t1 = type.get(ctx.op1);
      Type t2 = type.get(ctx.op2);


      // 2. CASOS ENVOLVENDO POINT                                   *
      
      boolean t1Point = t1.equals(pointType);
      boolean t2Point = t2.equals(pointType);

      if (t1Point || t2Point) {
         // 2.1 point ± point
         if (t1Point && t2Point) {
               type.put(ctx, pointType);
               return true;
         }
         // 2.2 point ± num  OU  num ± point      ---------- Descomentar se for aceite!
         /* if ((t1Point && isScalarForPoint(t2)) ||
            (t2Point && isScalarForPoint(t1))) {
            type.put(ctx, pointType);
            return true;
         } */
         // 2.3 Qualquer outro é erro
         ErrorHandling.printError(ctx, String.format("Operação '%s' não permitida entre tipos \"%s\" e \"%s\".", operation, t1, t2));
         return false;
      }

      
      //* 3. CASO ESPECÍFICO: Concatenação de strings                  *
      
      if (t1.equals(stringType) && t2.equals(stringType)) {
         if (operation.equals("+")) {
            type.put(ctx, stringType);
            return true;
         }
         ErrorHandling.printError(ctx, String.format("Operação '%s' não permitida entre strings.", operation));
         return false;
      }

      // 3.1 Cast implicito para string
      if (t1.equals(stringType) && isCastableTo(t2, t1)) {
         type.put(ctx, stringType);
         return true;
      }
      
      //* 4. ÂNGULOS: só faz sentido somar/subtrair dois ângulos       *
      
      if (t1.equals(angleType) ^ t2.equals(angleType)) {           // XOR
         ErrorHandling.printError(ctx,
               String.format("Operação '%s' não permitida entre \"%s\" e \"%s\".", operation, t1, t2));
         return false;
      }
      if (t1.equals(angleType) && t2.equals(angleType)) {
         type.put(ctx, angleType);
         return true;
      }
      
      //* 5. RESTO: Números (integer / real)                          *
      
      if (!t1.subtype(realType) || !t2.subtype(realType)) {
         ErrorHandling.printError(ctx,
               String.format("Operação '%s' não permitida entre \"%s\" e \"%s\".", operation, t1, t2));
         return false;
      }

      // Se algum operando é real, resultado é real; caso contrário integer
      type.put(ctx, (t1.equals(realType) || t2.equals(realType)) ? realType : integerType);
      return true;
   }


   @Override public Boolean visitBitShift(mus2Parser.BitShiftContext ctx) {
      // Visitar os operandos
      if (!visit(ctx.op1)) { return false; }
      if (!visit(ctx.op2)) { return false; }

      // Obter tipos das expressões
      String operation = ctx.op.getText();
      Type op1Type = type.get(ctx.op1);
      Type op2Type = type.get(ctx.op2);
      
      // Bitwire apenas funciona com inteiros
      if (op1Type != integerType || op2Type != integerType) {
         ErrorHandling.printError(ctx, String.format("Operation \'%s\' not permitted between types \"%s\" and \"%s\".", operation, op1Type, op2Type));
         return false;
      }

      type.put(ctx, integerType);
      return true;
   }

   @Override public Boolean visitExprPoint(mus2Parser.ExprPointContext ctx) {
      if (!visit(ctx.point())) { return false; }
      
      type.put(ctx, type.get(ctx.point())); // Em princípio é sempre point
      return true;
   }

	@Override public Boolean visitRelational(mus2Parser.RelationalContext ctx) {
      // Visitar os operandos
      if (!visit(ctx.op1)) { return false; }
      if (!visit(ctx.op2)) { return false; }

      // Obter tipos das expressões
      String operation = ctx.op.getText();
      Type op1Type = type.get(ctx.op1);
      Type op2Type = type.get(ctx.op2);

      // Permite apenas números e ângulos (mudar se for para permitir outros tipos)
      if ((!op1Type.subtype(realType) || !op2Type.subtype(realType)) && ((!op1Type.subtype(booleanType) && !op2Type.subtype(booleanType)))) {
         ErrorHandling.printError(ctx, String.format("Operation \'%s\' not permitted between types \"%s\" and \"%s\".", operation, op1Type, op2Type));
         return false;
      }

      type.put(ctx, booleanType);
      return true;
   }
	
	@Override public Boolean visitNumFromMus(mus2Parser.NumFromMusContext ctx) {
      if (!visit(ctx.musValue())) { return false; }

      type.put(ctx, type.get(ctx.musValue()));
      return true;
   }

   /*
   @Override public Boolean visitNumFromMemberAccess(mus2Parser.NumFromMemberAccessContext ctx) {
      if (!visit(ctx.memberAccess())) { return false; }

      type.put(ctx, type.get(ctx.memberAccess()));
      return true;
   }
   */
   
   

   @Override public Boolean visitExprPose(mus2Parser.ExprPoseContext ctx) {
      if (!visit(ctx.pose())) { return false; }
      
      type.put(ctx, type.get(ctx.pose())); // Em princípio é sempre pose
      return true;
   }

   @Override public Boolean visitNumExprName(mus2Parser.NumExprNameContext ctx) {
      String id = ctx.NAME().getText();

      if (!idDefined(ctx, id, true)) {
         return false;
      }

      type.put(ctx, symbolTable.getSymbol(id).type());
      return true;
   }

   @Override public Boolean visitNumExprReal(mus2Parser.NumExprRealContext ctx) {
      type.put(ctx, realType);
      return true;
   }

   @Override public Boolean visitPostfix(mus2Parser.PostfixContext ctx) {
      if (!visit(ctx.expr())) { return false; }
      
      // Se tipo não é compatível com real está mal
      if (!type.get(ctx.expr()).subtype(realType)) {
         ErrorHandling.printError(ctx, String.format("Cannot do postfix incrementation/decrementation on type \"%s\"", type.get(ctx.expr())));
         return false;
      }

      // Type mantêm-se em relação a expr
      type.put(ctx, type.get(ctx.expr()));
      return true;
   }

   @Override public Boolean visitBitXor(mus2Parser.BitXorContext ctx) {
      // Visitar os operandos
      if (!visit(ctx.op1)) { return false; }
      if (!visit(ctx.op2)) { return false; }

      // Obter tipos das expressões
      String operation = ctx.op.getText();
      Type op1Type = type.get(ctx.op1);
      Type op2Type = type.get(ctx.op2);
      
      // Bitwire apenas funciona com inteiros
      if (op1Type != integerType || op2Type != integerType) {
         ErrorHandling.printError(ctx, String.format("Operation \'%s\' not permitted between types \"%s\" and \"%s\".", operation, op1Type, op2Type));
         return false;
      }

      type.put(ctx, integerType);
      return true;
   }

   @Override public Boolean visitExprList(mus2Parser.ExprListContext ctx) {
      // Obter o tipo dos elementos da lista (há sempre uma expr, então vê-se por aí)
      if (!visit(ctx.expr(0))) {
         return false;
      }
      Type ofType = type.get(ctx.expr(0));
      
      // Verificar se todos os tipos são iguais
      for (int i = 1; i < ctx.expr().size(); i++) {
         //mus2Parser.ExprContext expr : ctx.expr()
         if (!visit(ctx.expr(i))) {
            return false;
         }
         
         Type exprType = type.get(ctx.expr(i));
         if (!ofType.equals(exprType)) {
            ErrorHandling.printError(ctx, String.format("List should have type \"%s\", instead got \"%s\".", ofType, exprType));
            return false;
         }
      }

      type.put(ctx, new ListType(ofType));
      return true;
   }

   @Override public Boolean visitBitAnd(mus2Parser.BitAndContext ctx) {
      // Visitar os operandos
      if (!visit(ctx.op1)) { return false; }
      if (!visit(ctx.op2)) { return false; }

      // Obter tipos das expressões
      String operation = ctx.op.getText();
      Type op1Type = type.get(ctx.op1);
      Type op2Type = type.get(ctx.op2);
      
      // Bitwire apenas funciona com inteiros
      if (op1Type != integerType || op2Type != integerType) {
         ErrorHandling.printError(ctx, String.format("Operation \'%s\' not permitted between types \"%s\" and \"%s\".", operation, op1Type, op2Type));
         return false;
      }

      type.put(ctx, integerType);
      return true;
   }

   @Override public Boolean visitMemberAccess(mus2Parser.MemberAccessContext ctx) {
      String id = ctx.NAME().getText();
      if (!idDefined(ctx, id, true)) {
         return false;
      }

      Symbol<?> nameSymbol = symbolTable.getSymbol(id);
      Type lastType = nameSymbol.type();
      
      for (mus2Parser.MemberContext memberContext : ctx.member()) {
         if (!visit(memberContext)) { return false; }
         
         // Símbolo tem que ter membros
         if (!(lastType instanceof MemberType)) {
            ErrorHandling.printError(ctx, String.format("Type \"%s\" of \"%s\" does not accept members!", nameSymbol.type(), nameSymbol));
            return false;
         }
         MemberType lastMemberType = (MemberType) lastType;

         Member memberMember = member.get(memberContext);

         // Tipo do membro tem que ser válido
         if (!lastMemberType.isValidMember(memberMember)) {
            ErrorHandling.printError(ctx, String.format("Type \"%s\" of \"%s\" does not have a \"%s\" member!", nameSymbol.type(), nameSymbol, memberMember.name()));
            return false;
         }

         lastType = memberMember.type();
      }

      type.put(ctx, lastType);
      return true;
   }

   @Override public Boolean visitMember(mus2Parser.MemberContext ctx) {
      switch (((TerminalNode) ctx.getChild(0)).getText()) {
         case "x":
            member.put(ctx, xMember);
            break;
         case "y":
            member.put(ctx, yMember);
            break;
         case "h":
            member.put(ctx, hMember);
            break;
         case "position":
            member.put(ctx, positionMember);
            break;
         case "id":
            member.put(ctx, idMember);
            break;
         case "walls":
            member.put(ctx, wallsMember);
            break;
         case "corners":
            member.put(ctx, cornersMember);
            break;
         case "targets":
            member.put(ctx, targetsMember);
            break;
         case "beacons":
            member.put(ctx, beaconsMember);
            break;
         case "spots":
            member.put(ctx, spotsMember);
            break;
         case "radius":
            member.put(ctx, radiusMember);
            break;
         case "height":
            member.put(ctx, heightMember);
            break;
         default:
            System.err.println("[\033[0;31m ERROR \033[0m]: " + ctx.getChild(0).getText() + " member unknown, defaulting to \"x\"...");
            member.put(ctx, xMember);
            break;
      }
      
      return true;
   }

   @Override public Boolean visitAngleType(mus2Parser.AngleTypeContext ctx) {
      type.put(ctx, angleType);  // Definir tipo
      return true;
   }
   
   @Override public Boolean visitRealType(mus2Parser.RealTypeContext ctx) {
      type.put(ctx, realType);   // Definir tipo
      return true;
   }
   
   @Override public Boolean visitIntegerType(mus2Parser.IntegerTypeContext ctx) {
      type.put(ctx, integerType);   // Definir tipo
      return true;
   }
   
   @Override public Boolean visitStringType(mus2Parser.StringTypeContext ctx) {
      type.put(ctx, stringType); // Definir tipo
      return true;
   }
   
   @Override public Boolean visitSceneType(mus2Parser.SceneTypeContext ctx) {
      type.put(ctx, sceneType);  // Definir tipo
      return true;
   }

   @Override public Boolean visitBooleanType(mus2Parser.BooleanTypeContext ctx) {
      type.put(ctx, booleanType);
      return true;
   }

	@Override public Boolean visitTargetType(mus2Parser.TargetTypeContext ctx) {
      type.put(ctx, targetType);
      return true;
   }

   @Override public Boolean visitPointType(mus2Parser.PointTypeContext ctx) {
      type.put(ctx, pointType);
      return true;
   }

	@Override public Boolean visitBeaconType(mus2Parser.BeaconTypeContext ctx) {
      type.put(ctx, beaconType);
      return true;
   }
   
   @Override public Boolean visitPoseType(mus2Parser.PoseTypeContext ctx) {
      type.put(ctx, poseType);
      return true;
   }

	@Override public Boolean visitWallType(mus2Parser.WallTypeContext ctx) {
      type.put(ctx, wallType);
      return true;
   }

   @Override public Boolean visitListType(mus2Parser.ListTypeContext ctx) {
      // Visit the element type
      if (!visit(ctx.dataType())) {
         return false;
      }
      Type elementType = type.get(ctx.dataType());
      type.put(ctx, new ListType(elementType));
      return true;
   }

   @Override public Boolean visitTextRead(mus2Parser.TextReadContext ctx) {
      if (!visit(ctx.readCall())) { return false; }
      type.put(ctx, type.get(ctx.readCall())); // Há de ser sempre string 
      return true;
   }

   @Override public Boolean visitTextDirect(mus2Parser.TextDirectContext ctx) {
      type.put(ctx, stringType);
      return true;
   }

   @Override public Boolean visitLoadCall(mus2Parser.LoadCallContext ctx) {
      // Caso seja textExpr
      if (ctx.textExpr() != null) {
         if (!visit(ctx.textExpr())) { return false; }
         
         type.put(ctx, sceneType);
         return true;
      }
      
      String id = ctx.NAME().getText();
      if (!idDefined(ctx, id, true)) {
         return false;
      }

      Type idType = symbolTable.getSymbol(id).type();
      if (!idType.equals(stringType)) {
         ErrorHandling.printError(ctx, String.format("Identifier \"%s\" must be of type \"string\", instead got \"%s\".", id, idType));
         return false;
      }
   
      type.put(ctx, sceneType);
      return true;
   }

   @Override public Boolean visitReadCall(mus2Parser.ReadCallContext ctx) {
      // Caso seja textExpr
      if (ctx.textExpr() != null) {
         if (!visit(ctx.textExpr())) { return false; }
         
         type.put(ctx, stringType);
         return true;
      }

      String id = ctx.NAME().getText();
      if (!idDefined(ctx, id, true)) {
         return false;
      }

      Type idType = symbolTable.getSymbol(id).type();
      if (!idType.equals(stringType)) {
         ErrorHandling.printError(ctx, String.format("Identifier \"%s\" must be of type \"string\", instead got \"%s\".", id, idType));
         return false;
      }

      type.put(ctx, stringType);
      return true;
   }

   @Override public Boolean visitRunCall(mus2Parser.RunCallContext ctx) {
      // Verificar se name está definido e é um behavior
      String id = ctx.NAME(0).getText();
      if (!idDefined(ctx, id, true)) {
         return false;
      }

      if (!(symbolTable.getSymbol(id) instanceof BehaviorSymbol)) {
         ErrorHandling.printError(ctx, String.format("Identifier \"%s\" must be a behavior, instead got \"%s\".", id, symbolTable.getSymbol(id).name()));
         return false;
      }

      // Definir símbolo a ser chamado
      currentCalledBehavior = (BehaviorSymbol<?>) symbolTable.getSymbol(id);
      if (ctx.withCall() == null) {
         if (currentCalledBehavior.numberOfNecessaryInputs() > 0) {
            ErrorHandling.printError(ctx, String.format("Identifier \"%s\" expected at least %d inputs, called with %d!", id, currentCalledBehavior.inputs().size(), 0));
            return false;
         }
         return true;
      }
      
      if (ctx.TO() != null){
          if ( currentCalledBehavior.output() == null ){
             ErrorHandling.printError(ctx, String.format("Behavior \"%s\" has is of type void and cannot be assigned to a variable", currentCreatedBehavior.name()));
             return false;
          }
      }
      
      return visit(ctx.withCall());
   }

   @Override public Boolean visitArgument(mus2Parser.ArgumentContext ctx) {
      if (!visit(ctx.expr())) {
         return false;
      }

      // Criar simbolo do input
      type.put(ctx, type.get(ctx.expr()));
      InputSymbol<?> symbol = new InputSymbol<>(ctx.NAME().getText(), type.get(ctx.expr()));
      inputSymbol.put(ctx, symbol);
      return true;
   }

   @Override public Boolean visitPrintCall(mus2Parser.PrintCallContext ctx) {
      // Tipos que print permite
      //final Set<Type> printTypes = new HashSet<>();
      //printTypes.add(stringType);   printTypes.add(angleType);
      //printTypes.add(integerType);  printTypes.add(realType);
      //printTypes.add(sceneType);    printTypes.add(new ListType());
      //printTypes.add(pointType);    printTypes.add(poseType);

      for (mus2Parser.ExprContext expr : ctx.expr()) {
         if (!visit(expr)) {
            return false;
         }

         // Tipo da expressão que está a ser impressa
         Type valueType = type.get(expr);
         type.put(ctx, valueType); // Penso que isto é opcional por agora

         //if (!printTypes.contains(valueType)) {
         //   ErrorHandling.printError(ctx, String.format("Type \"%s\" (from %s) not allowed in print statement.", valueType, expr.getText()));
         //   return false;
         //}
      }
      
      return true;
   }

   @Override public Boolean visitAliasDef(mus2Parser.AliasDefContext ctx) {
      if (!visit(ctx.dataType())) { return false; }

      Type aliasDataType = type.get(ctx.dataType());
      String id = ctx.NAME().getText();

      // Verificar se não está a ser definido duas vezes no mesmo contexto
      if (symbolTable.containsIdHere(id)) {
         ErrorHandling.printError(ctx, String.format("Identifier \"%s\" was already defined in this context!", id));
         return false;
      }

      if (!visit(ctx.expr())) { return false; }

      // Verificar compatibilidade
      Type exprType = type.get(ctx.expr());
      if (!exprType.subtype(aliasDataType)) {
         ErrorHandling.printError(ctx, String.format("Type \"%s\" is not compatible with \"%s\"!", exprType, aliasDataType));
         return false;
      }

      // Colocar símbolo na tabela
      Symbol<?> aliasSymbol = new AliasSymbol<>(id, aliasDataType);
      aliasSymbol.setValueDefined(true);
      symbolTable.put(id, aliasSymbol);

      return true;
   }

   @Override public Boolean visitWhileCall(mus2Parser.WhileCallContext ctx) {
      // Visit the condition expression
      if (!visit(ctx.expr())) {
         return false;
      }

      Type condType = type.get(ctx.expr());
      if (!condType.equals(booleanType)) {
         ErrorHandling.printError(ctx, "while condition must be a boolean expression, got " + condType.name());
         return false;
      }

      // Visit the body in a new context
      symbolTableDown();
      boolean res = visit(ctx.body());
      symbolTableUp();
      return res;
   }

   @Override public Boolean visitIfCall(mus2Parser.IfCallContext ctx) {
      // Visit the condition expression
      if (!visit(ctx.expr(0))) {
         return false;
      }
      Type condType = type.get(ctx.expr(0));
      if (!condType.equals(booleanType)) {
         ErrorHandling.printError(ctx, "if condition must be a boolean expression, got " + condType.name());
         return false;
      }

      // Visit the body and else ifs
      symbolTableDown();
      boolean res = visit(ctx.body(0));
      symbolTableUp();

      for (int i = 1; i < ctx.expr().size() - 1; i++) {
         if (!visit(ctx.expr(i))) { return false; }
         symbolTableDown();
         res = res && visit(ctx.body(i));
         symbolTableUp();

         condType = type.get(ctx.expr(i));
         if (!condType.equals(booleanType)) {
            ErrorHandling.printError(ctx, "else if condition must be a boolean expression, got " + condType.name());
            return false;
         }
      }
      
      // Visit else body if it exists
      boolean hasElseBody = ctx.body().size() != ctx.expr().size();
      mus2Parser.BodyContext elseBody = ctx.body().get(ctx.body().size()-1);
      if (hasElseBody) {
         res = res && visit(elseBody);
      }
      return res;
   }

   @Override public Boolean visitForeachCall(mus2Parser.ForeachCallContext ctx) {
      // Visit the list expression
      if (!visit(ctx.expr())) {
         return false;
      }
      Type exprType = type.get(ctx.expr());
      if (!(exprType.equals(listType))) {
         ErrorHandling.printError(ctx, "'for each' expects a list expression, got " + exprType.name());
         return false;
      }
      ListType exprListType = (ListType) exprType;

      String id = ctx.NAME().getText();
      boolean definedInForeach = !symbolTable.containsIdFull(id); // True se a variável foi definida só neste loop

      if (!definedInForeach && !symbolTable.getSymbol(id).type().subtype(exprListType.getOfType())) {
         ErrorHandling.printError(ctx, String.format("Type \"%s\" (from \"%s\") is incompatible with \"%s\".", symbolTable.getSymbol(id).type(), id, exprListType.getOfType()));
         return false;
      }

      // Visit the body in a new context (also with the variable symbol)
      symbolTableDown();
      if (definedInForeach) { // Add symbol if it didn't exist before
         VariableSymbol<?> variableSymbol = new VariableSymbol<>(id, exprListType.getOfType());
         variableSymbol.setValueDefined(true);
         symbolTable.put(id, variableSymbol);
      } else {
         symbolTable.getSymbol(id).setValueDefined(true);
      }
      boolean res = visit(ctx.body());
      symbolTableUp();
      return res;
   }

   @Override public Boolean visitTargetSense(mus2Parser.TargetSenseContext ctx) {
      if (!visit(ctx.expr())) { return false; }
      if (!integerType.subtype(type.get(ctx.expr()))) {
         ErrorHandling.printError(ctx, String.format("Type \"%s\" is incompatible with \"%s\".", integerType, type.get(ctx.expr())));
         return false;
      }
      
      type.put(ctx, booleanType);
      return true;
   }

   @Override public Boolean visitTargetCount(mus2Parser.TargetCountContext ctx) {
      type.put(ctx, integerType);
      return true;
   }

   @Override public Boolean visitFloorCall(mus2Parser.FloorCallContext ctx) {
      type.put(ctx, integerType);
      return true;
   }

   @Override public Boolean visitGpsCall(mus2Parser.GpsCallContext ctx) {
      type.put(ctx, pointType);
      return true;
   }

   @Override public Boolean visitInfraredCall(mus2Parser.InfraredCallContext ctx) {
      if (!visit(ctx.expr())) { return false; }
      if (!integerType.subtype(type.get(ctx.expr()))) {
         ErrorHandling.printError(ctx, String.format("Type \"%s\" is incompatible with \"%s\".", integerType, type.get(ctx.expr())));
         return false;
      }

      type.put(ctx, realType);
      return true;
   }

   @Override public Boolean visitBumperCall(mus2Parser.BumperCallContext ctx) {
      type.put(ctx, booleanType);
      return true;
   }
   
   @Override public Boolean visitExport(mus2Parser.ExportContext ctx){
      // just need to verify that the var is defined and it is a  scene

      String id = ctx.NAME().getText();

      if (!idDefined(ctx, id, true)) {
         return false;
      }

      // veridy var tupe
      Symbol<?> symbol = symbolTable.getSymbol(id);
      if (symbolTable.getSymbol(id).type() != sceneType) {
         ErrorHandling.printError(ctx, String.format("Identifier \"%s\" should have \"scene\" type here, got %s", id, symbol.type()));
         return false;
      }

      return true;
   }
   
   // Cria uma nova tabela de símbolos que é 'filha' da atual
   private void symbolTableDown() {
      symbolTable = new SymbolTable(symbolTable);
   }

   // Muda a tabela de símbolos para a tabela acima dela (se for possível)
   private boolean symbolTableUp() {
      if (symbolTable.isRoot()) {
         return false;
      }

      symbolTable = symbolTable.getAboveTable();
      return true;
   }

   // Retorna true se símbolo existe
   private boolean idExists(ParserRuleContext ctx, String id, boolean full) {
      if (full) {
         if (!symbolTable.containsIdFull(id)) {
            ErrorHandling.printError(ctx, String.format("Identifier \"%s\" was not defined!", id));
            return false;
         }
      } else {
         if (!symbolTable.containsIdHere(id)) {
            ErrorHandling.printError(ctx, String.format("Identifier \"%s\" was not defined!", id));
            return false;
         }
      }

      return true;
   }
   
   // Retorna true se símbolo está definido
   private boolean idDefined(ParserRuleContext ctx, String id, boolean full) {
      if (!idExists(ctx, id, full)) {
         return false;
      }
      
      // Verificar se tem valor definido (símbolos de input e behavior não precisam explicitamente de ter valor definido no comportamento)
      Symbol<?> symbol = symbolTable.getSymbol(id);
      if (!symbol.valueDefined() && !(symbol instanceof InputSymbol) && !(symbol instanceof BehaviorSymbol)) {
         ErrorHandling.printError(ctx, String.format("Identifier \"%s\" has no value defined!", id));
         return false;
      }

      return true;
   }
   //private boolean isNumeric(Type t) {
   // return t.equals(integerType) || t.equals(realType) || t.equals(angleType);
   //}
   //
   //private boolean isPoint(Type t) {
   // return t.equals(pointType);
   //}

   private boolean isScalarForPoint(Type t) {
      return t.equals(integerType) || t.equals(realType);   // ***sem angle***
   }

   // True se t2(t1) é possível
   private boolean isCastableTo(Type t1, Type t2) {
      // Listas são castable se os 'of' são castable
      if ((t1 instanceof ListType) && (t2 instanceof ListType)) {
         return isCastableTo(((ListType)t1).getOfType(), ((ListType)t2).getOfType());
      }
      
      if (castingTable.get(t1) == null || castingTable.get(t2) == null) {
         return false;
      }
      
      return t1.equals(t2) || castingTable.get(t1).contains(t2);
   }



   

   

   

   
}
