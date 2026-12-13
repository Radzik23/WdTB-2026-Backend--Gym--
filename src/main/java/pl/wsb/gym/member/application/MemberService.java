package pl.wsb.gym.member.application;

import org.springframework.stereotype.Service;
import pl.wsb.gym.member.repository.MemberRepository;

@Service
public class MemberService {

    private final MemberRepository members;

    public MemberService(MemberRepository members) {
        this.members = members;
    }
}