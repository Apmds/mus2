public class PoseType extends MemberType {
    
    public PoseType() {
        super("pose", new XMember(), new YMember(), new HMember(), new PositionMember());
    }
}