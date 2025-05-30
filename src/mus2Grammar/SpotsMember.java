public class SpotsMember extends Member {
    public SpotsMember() {
        super("spots", new ListType(new PoseType()));
    }
}