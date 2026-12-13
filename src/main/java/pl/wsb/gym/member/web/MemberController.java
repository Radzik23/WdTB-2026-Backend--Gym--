package pl.wsb.gym.member.web;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.support.ServletUriComponentsBuilder;
import pl.wsb.gym.member.application.MemberService;
import pl.wsb.gym.member.dto.MemberResponseDTO;
import pl.wsb.gym.member.dto.MembershipStatsResponseDTO;
import pl.wsb.gym.member.dto.NewMemberRequestDTO;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/members")
public class MemberController {

    private final MemberService service;

    public MemberController(MemberService service) {
        this.service = service;
    }

    @GetMapping
    public List<MemberResponseDTO> all() {
        return service.all();
    }

    @GetMapping("/{id}")
    public MemberResponseDTO byId(@PathVariable Long id) {
        return service.byId(id);
    }

    @GetMapping("/membership-stats")
    public List<MembershipStatsResponseDTO> membershipStats() {
        return service.membershipStats();
    }

    @PostMapping
    public ResponseEntity<MemberResponseDTO> create(@Valid @RequestBody NewMemberRequestDTO request) {
        MemberResponseDTO saved = service.create(request);
        URI location = ServletUriComponentsBuilder.fromCurrentRequest()
                .path("/{id}")
                .buildAndExpand(saved.getId())
                .toUri();
        return ResponseEntity.created(location).body(saved);
    }
}