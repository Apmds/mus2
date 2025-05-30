package member;
import type.ListType;
import type.WallType;

public class WallsMember extends Member {
    public WallsMember() {
        super("walls", new ListType(new WallType()));
    }
}