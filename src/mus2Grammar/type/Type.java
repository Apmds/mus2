package type;

public abstract class Type {
    protected final String name;

    protected Type(String name) {
        this.name = name;
    }
    
    public String name()  {
        return name;
    }

    // Retorna true se este tipo é subtipo de outro
    public boolean subtype(Type other) {
        return name.equals(other.name());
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
        Type other = (Type) obj;
        if (name == null) {
            if (other.name != null)
                return false;
        } else if (!name.equals(other.name))
            return false;
        return true;
    }

    
}