package member;
import type.ListType;
import type.TargetType;

public class TargetsMember extends Member {
    public TargetsMember() {
        super("targets", new ListType(new TargetType()));
    }
}