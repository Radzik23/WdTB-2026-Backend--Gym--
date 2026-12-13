package pl.wsb.gym.member.dto;

import pl.wsb.gym.member.repository.MembershipStats;

import java.math.BigDecimal;

public class MembershipStatsResponseDTO {

    private final String membershipName;
    private final long memberCount;
    private final BigDecimal totalRevenue;

    public MembershipStatsResponseDTO(String membershipName, long memberCount, BigDecimal totalRevenue) {
        this.membershipName = membershipName;
        this.memberCount = memberCount;
        this.totalRevenue = totalRevenue;
    }

    public static MembershipStatsResponseDTO from(MembershipStats s) {
        return new MembershipStatsResponseDTO(
                s.getMembershipName(),
                s.getMemberCount(),
                s.getTotalRevenue()
        );
    }

    public String getMembershipName() { return membershipName; }
    public long getMemberCount() { return memberCount; }
    public BigDecimal getTotalRevenue() { return totalRevenue; }
}
