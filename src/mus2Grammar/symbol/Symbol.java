package symbol;
import type.Type;

public abstract class Symbol<T> {
    private String name;
    private Type type;
    private boolean valueDefined;
    protected T value;
    
    public Symbol(String name, Type type) {
        this.type = type;
        this.name = name;
        this.valueDefined = false;
    }

    public void setValue(T value) {
        this.value = value;
    }
    
    public String name() {
        return name;
    }

    public Type type() {
        return type;
    }

    public T value() {
        return value;
    }

    public void setValueDefined(boolean valueDefined) {
        this.valueDefined = valueDefined;
    }

    public boolean valueDefined() {
        return this.valueDefined;
    }

    @Override
    public String toString() {
        return name;
    }
}