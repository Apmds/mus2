package type;
import member.CornersMember;
import member.HeightMember;
import member.IdMember;

public class WallType extends MemberType {

    public WallType() {
        super("wall", new IdMember(), new CornersMember(), new HeightMember());
    }
}