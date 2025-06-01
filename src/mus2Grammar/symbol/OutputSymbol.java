package symbol;

import type.Type;

public class OutputSymbol<T> extends Symbol<T> {
    private boolean predefined = false;

    public OutputSymbol(String name, Type type) {
        super(name, type);
    }

    public boolean predefined() {
        return predefined;
    }

    public void setPredefined(boolean newval) {
        predefined = newval;
    }
}
