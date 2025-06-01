package type;
import member.IdMember;
import member.PositionMember;
import member.RadiusMember;

public class TargetType extends MemberType {
    public TargetType() {
        super("target", new IdMember(), new PositionMember(), new RadiusMember());
        castableToTypes.add(new StringType());
    }
}