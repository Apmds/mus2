package type;
public class AngleType extends Type {
    public AngleType() {
        super("angle");
        castableToTypes.add(new RealType());
        castableToTypes.add(new IntegerType());
        castableToTypes.add(new StringType());
    }
    
    @Override
    public boolean subtype(Type other) {
        return super.subtype(other) || other.name().equals("real") || other.name().equals("integer");
    }
}