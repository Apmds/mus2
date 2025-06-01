package symbol;
import java.util.HashMap;
import java.util.Map;

public class SymbolTable {
    private Map<String, Symbol<?>> symbols;
    private SymbolTable aboveTable;   // tabela "mais geral"

    public SymbolTable(SymbolTable above) {
        aboveTable = above;
        symbols = new HashMap<>();
    }

    // Tabela "raíz"
    public SymbolTable() {
        this(null);
    }

    public void put(String id, Symbol<?> value) {
        symbols.put(id, value);
    }

    // Arranjar nomes melhores: retornam true se id existe nesta tabela específica, ou aqui e na(s) tabela(s) acima, respetivamente
    public boolean containsIdHere(String id) {
        return symbols.containsKey(id);
    }

    public boolean containsIdFull(String id) {
        if (containsIdHere(id)) {
            return true;
        }

        if (aboveTable != null) {
            return aboveTable.containsIdFull(id);
        }

        return false;
    }

    public SymbolTable getAboveTable() {
        return aboveTable;
    }

    public Symbol<?> getSymbol(String id) {
        if (containsIdHere(id)) {
            return symbols.get(id);
        }

        if (aboveTable != null) {
            return aboveTable.getSymbol(id);
        }

        return null;
    }
    public boolean isRoot() {
        return getAboveTable() == null;
    }

    @Override
    public String toString() {
        return symbols.toString() + ((aboveTable != null) ? ("\n" + aboveTable.toString()):(""));
    }
}