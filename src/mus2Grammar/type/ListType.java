package type;
public class ListType extends Type {
    private Type of;

    public ListType(Type of) {
        super("list");
        this.of = of;
    }

    public ListType() {
        this(new AnyType());
    }

    public Type getOfType() {
        if (of instanceof AnyType) {
            throw new IllegalStateException("Cannot call getOfType on ListType created without an 'of' type!");
        }
        return of;
    }

    @Override
    public boolean subtype(Type other) {
        if (!(other instanceof ListType)) {
            return super.subtype(other);
        }

        // Comparar se os 'of' também são compatíveis
        ListType otherList = (ListType) other;
        return this.of.subtype(otherList.of);
    }

    @Override
    public String toString() {
        return super.toString() + " of " + of.toString();
    }

    @Override
    public int hashCode() {
        final int prime = 31;
        int result = super.hashCode();
        result = prime * result + ((of == null) ? 0 : of.hashCode());
        return result;
    }
    
    @Override
    public boolean equals(Object obj) {         // Compara também o 'of'
        if (this == obj)
            return true;
        if (!super.equals(obj))
            return false;
        if (getClass() != obj.getClass())
            return false;

        if (this.of instanceof AnyType) {       // Quando 'of' é anytype, não contar na comparação
            return true;
        }

        ListType other = (ListType) obj;
        if (of == null) {
            if (other.of != null)
                return false;
        } else if (of instanceof AnyType) {     // Quando 'of' é anytype, não contar na comparação
            return true;
        } else if (!of.equals(other.of))
            return false;
        return true;
    }
}