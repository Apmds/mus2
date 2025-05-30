public class BeaconsMember extends Member {
    public BeaconsMember() {
        super("beacons", new ListType(new BeaconType()));
    }
}