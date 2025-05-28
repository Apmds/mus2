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
}