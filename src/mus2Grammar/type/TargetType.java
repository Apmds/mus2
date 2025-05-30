package type;
import member.IdMember;
import member.PositionMember;

public class TargetType extends MemberType {
    public TargetType() {
        super("target", new IdMember(), new PositionMember());
    }    
}