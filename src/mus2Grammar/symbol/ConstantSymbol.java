package symbol;

import type.Type;

public class ConstantSymbol<T> extends Symbol<T> {
    private boolean valueSet;     // Valor concreto já definido
    
    public ConstantSymbol(String name, Type type) {
        super(name, type);
        valueSet = false;
    }

    @Override
    public void setValue(T value) {
        if (!valueSet) {
            super.setValue(value);
        }
        valueSet = true;
    }
}