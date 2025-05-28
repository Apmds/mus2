import java.util.HashSet;
import java.util.Set;

public abstract class MemberType extends Type {
    protected Set<String> members;

    protected MemberType(String name) {
        super(name);
        members = new HashSet<>();
    }
    
    public boolean isValidMember(String member) {
        return members.contains(member);
    }
}