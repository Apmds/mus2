package type;
public class RealType extends Type {
    public RealType() {
        super("real");
        castableToTypes.add(new AngleType());
        castableToTypes.add(new IntegerType());
        castableToTypes.add(new StringType());
    }
    
    @Override
    public boolean subtype(Type other) {
        return super.subtype(other) || other.name().equals("angle");
    }
}