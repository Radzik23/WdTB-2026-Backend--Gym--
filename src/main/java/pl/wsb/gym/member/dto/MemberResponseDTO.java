package pl.wsb.gym.member.dto;

import pl.wsb.gym.member.entity.Member;

import java.time.LocalDate;

public class MemberResponseDTO {

    private final Long id;
    private final String firstName;
    private final String lastName;
    private final LocalDate joinDate;
    private final String phone;
    private final String city;
    private final Long membershipId;
    private final String membershipName;

    public MemberResponseDTO(Long id, String firstName, String lastName, LocalDate joinDate,
                             String phone, String city, Long membershipId, String membershipName) {
        this.id = id;
        this.firstName = firstName;
        this.lastName = lastName;
        this.joinDate = joinDate;
        this.phone = phone;
        this.city = city;
        this.membershipId = membershipId;
        this.membershipName = membershipName;
    }

    public static MemberResponseDTO from(Member m) {
        return new MemberResponseDTO(
                m.getId(),
                m.getFirstName(),
                m.getLastName(),
                m.getJoinDate(),
                m.getContactInfo() != null ? m.getContactInfo().getPhone() : null,
                m.getContactInfo() != null ? m.getContactInfo().getCity() : null,
                m.getMembership() != null ? m.getMembership().getId() : null,
                m.getMembership() != null ? m.getMembership().getName() : null
        );
    }

    public Long getId() { return id; }
    public String getFirstName() { return firstName; }
    public String getLastName() { return lastName; }
    public LocalDate getJoinDate() { return joinDate; }
    public String getPhone() { return phone; }
    public String getCity() { return city; }
    public Long getMembershipId() { return membershipId; }
    public String getMembershipName() { return membershipName; }
}