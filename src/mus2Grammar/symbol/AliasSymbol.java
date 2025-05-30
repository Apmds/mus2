package symbol;

import type.Type;

public class AliasSymbol<T> extends Symbol<T> {
    public AliasSymbol(String name, Type type) {
        super(name, type);
    }
}