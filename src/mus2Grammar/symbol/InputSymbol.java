package symbol;

import type.Type;

public class InputSymbol<T> extends Symbol<T> {
    public InputSymbol(String name, Type type) {
        super(name, type);
    }
}
