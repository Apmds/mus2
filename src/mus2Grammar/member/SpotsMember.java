package member;
import type.ListType;
import type.PoseType;

public class SpotsMember extends Member {
    public SpotsMember() {
        super("spots", new ListType(new PoseType()));
    }
}