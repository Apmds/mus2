// Additional methods to add to mus2Compiler.java

// Update InputDef to handle default values
@Override public ST visitInputDef(mus2Parser.InputDefContext ctx) {
    ST module = stg.getInstanceOf("varArg");
    module.add("dtype", visit(ctx.dataType()));
    module.add("name", ctx.NAME().getText());
    
    // Handle default value if present
    if (ctx.EQUALS() != null) {
        // #TODO: Add default value handling in the stg template
        // Default values require a new template or modification to existing one
        module.add("defaultValue", visit(ctx.expr()));
    }
    
    return module;
}

// Handle pose type
@Override public ST visitPoseType(mus2Parser.PoseTypeContext ctx) {
    return stg.getInstanceOf("text").add("elem", "pose");
}

@Override public ST visitPoseVar(mus2Parser.PoseVarContext ctx) {
    return stg.getInstanceOf("text").add("elem", ctx.NAME().getText());
}

@Override public ST visitPoseFromMemberAccess(mus2Parser.PoseFromMemberAccessContext ctx) {
    return visit(ctx.memberAccess());
}

@Override public ST visitPoseFromExpr(mus2Parser.PoseFromExprContext ctx) {
    // #TODO: Add pose constructor template
    ST module = stg.getInstanceOf("text");
    module.add("elem", "pose({" + visit(ctx.expr(0)) + "," + visit(ctx.expr(1)) + "," + visit(ctx.expr(2)) + "})");
    return module;
}

@Override public ST visitPoseDirect(mus2Parser.PoseDirectContext ctx) {
    // #TODO: Add pose direct constructor template
    ST module = stg.getInstanceOf("text");
    module.add("elem", ctx.POSEV().getText());
    return module;
}

@Override public ST visitExprPose(mus2Parser.ExprPoseContext ctx) {
    return visit(ctx.pose());
}

// String concatenation
@Override public ST visitStringConcat(mus2Parser.StringConcatContext ctx) {
    ST module = stg.getInstanceOf("expression");
    module.add("op1", visit(ctx.textExpr(0)));
    module.add("op", "+");
    module.add("op2", visit(ctx.textExpr(1)));
    return module;
}

// LED state sensor
@Override public ST visitLedSense(mus2Parser.LedSenseContext ctx) {
    // #TODO: Add LED state sense template
    ST module = stg.getInstanceOf("text");
    String ledType = ctx.led.getText();
    module.add("elem", "Get" + ledType + "LedState()");
    return module;
}

// Scene element access
@Override public ST visitSceneElement(mus2Parser.SceneElementContext ctx) {
    // #TODO: Add scene element access template
    ST module = stg.getInstanceOf("text");
    String sceneName = ctx.NAME().getText();
    String member = ctx.member().getText();
    String index = visit(ctx.expr()).render();
    module.add("elem", sceneName + "." + member + "[" + index + "]");
    return module;
}

@Override public ST visitExprSceneElement(mus2Parser.ExprSceneElementContext ctx) {
    return visit(ctx.sceneElement());
}

// Scene iteration support
@Override public ST visitSceneIteration(mus2Parser.SceneIterationContext ctx) {
    // #TODO: Add scene iteration template
    ST module = stg.getInstanceOf("text");
    String sceneName = ctx.NAME().getText();
    String elementType = ctx.getChild(2).getText();
    module.add("elem", sceneName + "." + elementType);
    return module;
}

// Fix memberAccess to handle syntax change
@Override public ST visitMemberAccess(mus2Parser.MemberAccessContext ctx) {
    ST module = stg.getInstanceOf("objMemberAccess");
    module.add("obj_name", ctx.NAME().getText());
    module.add("member_name", visit(ctx.member()).render());
    return module;
}