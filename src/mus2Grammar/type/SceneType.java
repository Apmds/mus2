package type;
import member.BeaconsMember;
import member.SpotsMember;
import member.TargetsMember;
import member.WallsMember;

public class SceneType extends MemberType {
    public SceneType() {
        super("scene", new WallsMember(), new BeaconsMember(), new TargetsMember(), new SpotsMember());
        castableToTypes.add(new StringType());
    }
}