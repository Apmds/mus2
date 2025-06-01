package type;
public class IntegerType extends Type {
    public IntegerType() {
        super("integer");
        castableToTypes.add(new RealType());
        castableToTypes.add(new AngleType());
        castableToTypes.add(new StringType());
    }
    
    @Override
    public boolean subtype(Type other) {
        return super.subtype(other) || other.name().equals("real") || other.name().equals("angle");
    }
}