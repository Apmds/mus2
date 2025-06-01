package type;
public class AngleType extends Type {
    public AngleType() {
        super("angle");
    }
    
    @Override
    public boolean subtype(Type other) {
        return super.subtype(other) || other.name().equals("real") || other.name().equals("integer");
    }
}