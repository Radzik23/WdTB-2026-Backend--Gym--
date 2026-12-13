package pl.wsb.gym.member.web;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import pl.wsb.gym.member.application.MemberService;
import pl.wsb.gym.member.dto.MemberResponseDTO;
import pl.wsb.gym.member.dto.MembershipStatsResponseDTO;

import java.util.List;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    private final MemberService service;

    public MemberController(MemberService service) {
        this.service = service;
    }

    @GetMapping("/{id}")
    public MemberResponseDTO byId(@PathVariable Long id) {
        return service.byId(id);
    }

    @GetMapping("/membership-stats")
    public List<MembershipStatsResponseDTO> membershipStats() {
        return service.membershipStats();
    }
}
