package type;
import member.XMember;
import member.YMember;

public class PointType extends MemberType {

    public PointType() {
        super("point", new XMember(), new YMember());
        castableToTypes.add(new StringType());
    }
}