public class SceneType extends MemberType {
    public SceneType() {
        super("scene", new WallsMember(), new BeaconsMember(), new TargetsMember(), new SpotsMember());
    }
}