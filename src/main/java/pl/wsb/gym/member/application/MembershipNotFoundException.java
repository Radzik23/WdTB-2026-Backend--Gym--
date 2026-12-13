package pl.wsb.gym.member.application;

public class MembershipNotFoundException extends RuntimeException {

    public MembershipNotFoundException(Long id) {
        super("Membership not found: " + id);
    }
}