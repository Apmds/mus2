package member;
import type.BeaconType;
import type.ListType;

public class BeaconsMember extends Member {
    public BeaconsMember() {
        super("beacons", new ListType(new BeaconType()));
    }
}