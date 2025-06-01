package type;

import java.util.HashSet;
import java.util.Set;

public abstract class Type {
    protected final String name;
    protected Set<Type> castableToTypes;

    protected Type(String name, Type... castableTypes) {
        this.name = name;
        this.castableToTypes = new HashSet<>(Set.of(castableTypes));
    }
    
    public String name()  {
        return name;
    }

    // Retorna true se este tipo é subtipo de outro
    public boolean subtype(Type other) {
        return name.equals(other.name());
    }

    // Retorna true se este tipo pode fazer cast para outro
    public boolean castableTo(Type other) {
        return other.equals(this) || castableToTypes.contains(other);
    }

    @Override
    public String toString() {
        return name;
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