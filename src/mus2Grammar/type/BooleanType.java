package type;
public class BooleanType extends Type {
    public BooleanType() {
        super("boolean");
        castableToTypes.add(new StringType());
    }
}
