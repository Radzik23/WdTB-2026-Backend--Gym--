package pl.wsb.gym.member.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import pl.wsb.gym.member.entity.Member;

import java.time.LocalDate;
import java.util.List;

public interface MemberRepository extends JpaRepository<Member, Long> {

    // P1: klubowicze z karnetem o podanej nazwie, od ostatnio dołączonego
    List<Member> findByMembership_NameOrderByJoinDateDesc(String membershipName);

    // P2: klubowicze z co najmniej jedną rezerwacją w podanym okresie, każdy raz
    @Query("select distinct m from ClassReservation cr join cr.member m where cr.reservationDate between :from and :to")
    List<Member> findMembersWithReservationsBetween(@Param("from") LocalDate from, @Param("to") LocalDate to);

    // P3: zestawienie karnetów – nazwa, liczba klubowiczów, suma cen, od największej sumy
    @Query("""
            select ms.name as membershipName, count(m) as memberCount, sum(ms.price) as totalRevenue
            from Member m join m.membership ms
            group by ms.name
            order by sum(ms.price) desc
            """)
    List<MembershipStats> membershipStats();
}
