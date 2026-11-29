package pl.wsb.gym.member.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P3MemberRepositoryTest {

    @Autowired
    private MemberRepository members;

    @Test
    @DisplayName("P3 Które karnety sprzedają się najlepiej? Nazwa karnetu, liczba klubowiczów, suma cen, od największej sumy.")
    void p3MembershipStats() {
        List<MembershipStats> stats = members.membershipStats();

        assertThat(stats).hasSize(2);
        assertThat(stats.get(0).getMembershipName()).isEqualTo("Karnet Open");
        assertThat(stats.get(0).getMemberCount()).isEqualTo(2L);
    }
}
