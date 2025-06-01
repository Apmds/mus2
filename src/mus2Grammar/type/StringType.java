package type;
public class StringType extends Type {
    public StringType() {
        super("string");
        castableToTypes.add(new IntegerType());
        castableToTypes.add(new RealType());
        castableToTypes.add(new AngleType());
        castableToTypes.add(new PointType());
        castableToTypes.add(new PoseType());
    }
}