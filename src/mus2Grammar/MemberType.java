import java.util.HashSet;
import java.util.Set;

public abstract class MemberType extends Type {
    protected Set<Member> members;

    protected MemberType(String name, Member... members) {
        super(name);
        this.members = new HashSet<>();
        this.members.addAll(Set.of(members));
    }

    protected MemberType(String name) {
        this(name, new Member[] {});
    }
    
    public boolean isValidMember(Member member) {
        return members.contains(member);
    }
}