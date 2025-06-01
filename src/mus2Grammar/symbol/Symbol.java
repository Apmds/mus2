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

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = 1;
        result = prime * result + ((name == null) ? 0 : name.hashCode());
        return result;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj)
            return true;
        if (obj == null)
            return false;
        if (getClass() != obj.getClass())
            return false;
        Symbol<?> other = (Symbol<?>) obj;
        if (name == null) {
            if (other.name != null)
                return false;
        } else if (!name.equals(other.name))
            return false;
        return true;
    }

    
}