package pl.wsb.gym.member.repository;

import java.math.BigDecimal;

public interface MembershipStats {
    String getMembershipName();
    long getMemberCount();
    BigDecimal getTotalRevenue();
}
