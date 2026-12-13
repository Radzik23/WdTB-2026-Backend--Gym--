package pl.wsb.gym.member.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.gym.member.dto.MemberResponseDTO;
import pl.wsb.gym.member.dto.MembershipStatsResponseDTO;
import pl.wsb.gym.member.entity.Member;
import pl.wsb.gym.member.repository.MemberRepository;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class MemberService {

    private final MemberRepository members;

    public MemberService(MemberRepository members) {
        this.members = members;
    }

    public MemberResponseDTO byId(Long id) {
        return MemberResponseDTO.from(find(id));
    }

    public List<MembershipStatsResponseDTO> membershipStats() {
        return members.membershipStats().stream()
                .map(MembershipStatsResponseDTO::from)
                .toList();
    }

    private Member find(Long id) {
        return members.findById(id)
                .orElseThrow(() -> new MemberNotFoundException(id));
    }
}
