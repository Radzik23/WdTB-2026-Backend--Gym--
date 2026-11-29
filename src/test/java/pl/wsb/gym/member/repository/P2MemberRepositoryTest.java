package pl.wsb.gym.member.repository;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import pl.wsb.gym.member.entity.Member;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@DataJpaTest
class P2MemberRepositoryTest {

    @Autowired
    private MemberRepository members;

    @Test
    @DisplayName("P2 Którzy klubowicze zarezerwowali co najmniej jedne zajęcia w podanym okresie? Każdy klubowicz tylko raz.")
    void p2MembersWithReservationsInPeriod() {
        List<Member> found = members.findMembersWithReservationsBetween(
                LocalDate.of(2026, 11, 20),
                LocalDate.of(2026, 11, 22));

        assertThat(found).hasSize(2);
    }
}
