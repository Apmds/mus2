package symbol;

import type.Type;

public class InputSymbol<T> extends Symbol<T> {
    private boolean predefined = false;

    public InputSymbol(String name, Type type) {
        super(name, type);
    }

    public boolean predefined() {
        return predefined;
    }

    public void setPredefined(boolean newval) {
        predefined = newval;
    }
}
