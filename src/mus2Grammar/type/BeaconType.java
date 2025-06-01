package type;

import member.HeightMember;
import member.IdMember;
import member.PositionMember;

public class BeaconType extends MemberType {
    public BeaconType() {
        super("beacon", new IdMember(), new PositionMember(), new HeightMember());
    }
}