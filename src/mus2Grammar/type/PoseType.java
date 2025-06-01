package type;
import member.HMember;
import member.PositionMember;
import member.XMember;
import member.YMember;

public class PoseType extends MemberType {
    
    public PoseType() {
        super("pose", new XMember(), new YMember(), new HMember(), new PositionMember());
        castableToTypes.add(new StringType());
    }
}