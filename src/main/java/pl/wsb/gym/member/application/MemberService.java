package pl.wsb.gym.member.application;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import pl.wsb.gym.member.dto.MemberResponseDTO;
import pl.wsb.gym.member.dto.MembershipStatsResponseDTO;
import pl.wsb.gym.member.dto.NewMemberRequestDTO;
import pl.wsb.gym.member.entity.Member;
import pl.wsb.gym.member.repository.MemberRepository;
import pl.wsb.gym.membership.entity.Membership;
import pl.wsb.gym.membership.repository.MembershipRepository;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class MemberService {

    private final MemberRepository members;
    private final MembershipRepository memberships;

    public MemberService(MemberRepository members, MembershipRepository memberships) {
        this.members = members;
        this.memberships = memberships;
    }

    public List<MemberResponseDTO> all() {
        return members.findAll().stream()
                .map(MemberResponseDTO::from)
                .toList();
    }

    public MemberResponseDTO byId(Long id) {
        return MemberResponseDTO.from(find(id));
    }

    public List<MembershipStatsResponseDTO> membershipStats() {
        return members.membershipStats().stream()
                .map(MembershipStatsResponseDTO::from)
                .toList();
    }

    @Transactional
    public MemberResponseDTO create(NewMemberRequestDTO request) {
        Membership membership = memberships.findById(request.getMembershipId())
                .orElseThrow(() -> new MembershipNotFoundException(request.getMembershipId()));

        Member saved = members.save(new Member(
                request.getFirstName(),
                request.getLastName(),
                request.getJoinDate(),
                null,
                membership
        ));
        return MemberResponseDTO.from(saved);
    }

    private Member find(Long id) {
        return members.findById(id)
                .orElseThrow(() -> new MemberNotFoundException(id));
    }
}