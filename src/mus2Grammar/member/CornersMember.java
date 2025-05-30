package member;
import type.ListType;
import type.PointType;

public class CornersMember extends Member {
    public CornersMember() {
        super("corners", new ListType(new PointType()));
    }
}