package type;
import member.CornersMember;

public class WallType extends MemberType {

    public WallType() {
        super("wall", new CornersMember());
    }
}