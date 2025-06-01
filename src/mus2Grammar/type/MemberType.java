package type;
import java.util.HashSet;
import java.util.Set;

import member.Member;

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
    
    // Returna true se member é membro deste Tipo
    public boolean isValidMember(Member member) {
        return members.contains(member);
    }
}