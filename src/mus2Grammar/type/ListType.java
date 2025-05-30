package type;
public class ListType extends Type {
    private Type of;

    public ListType(Type of) {
        super("list");
        this.of = of;
    }

    public Type getOfType() {
        return of;
    }

    @Override
    public String toString() {
        return super.toString() + " of " + of.toString();
    }

    @Override
    public boolean equals(Object obj) {     // Compara também o 'of'
        if (this == obj)
            return true;
        if (!super.equals(obj))
            return false;
        if (getClass() != obj.getClass())
            return false;
        ListType other = (ListType) obj;
        if (of == null) {
            if (other.of != null)
                return false;
        } else if (!of.equals(other.of))
            return false;
        return true;
    }
}