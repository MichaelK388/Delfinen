package service;

import domain.*;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PaymentServiceTest {

    @Test
    void findMemberByNumberReturnsCorrectMember(){

        Member member = new Member(
                1,
                "John",
                LocalDate.of(2000, 1, 1),
                MembershipType.ACTIVE,
                SwimmerType.COMPETITION,
                List.of());

        PaymentService paymentService = new PaymentService();

        Member result = paymentService.findMemberByNumber(List.of(member), 1);

        assertEquals(member, result);
    }

    @Test
    void registerPaymentMarksMemberAsPaid(){

        Member member = new Member(
                1,
                "John",
                LocalDate.of(2000, 1, 1),
                MembershipType.ACTIVE,
                SwimmerType.COMPETITION,
                List.of());

        PaymentService paymentService = new PaymentService();

        paymentService.registerPayment(List.of(member), 1);

        assertTrue(member.hasPaid());
    }

    @Test
    void shouldCalculateTotalMembershipFee() {

        Member member1 = new Member(1, "Mads", LocalDate.of(2000, 1, 1),
                MembershipType.ACTIVE,
                SwimmerType.EXERCISE,
                new ArrayList<>()
        );

        Member member2 = new Member(2, "Peter", LocalDate.of(2010, 1, 1),
                MembershipType.ACTIVE,
                SwimmerType.EXERCISE,
                new ArrayList<>()
        );

        List<Member> members = new ArrayList<>();

        members.add(member1);
        members.add(member2);

        PaymentService service = new PaymentService();

        double result = service.calculateTotalMembershipFee(members);

        assertEquals(2600, result);
    }
    @Test
    void memberShouldBeInArrearsWhenNotPaid() {

        Member member = new Member(
                1,
                "John",
                LocalDate.of(2000, 1, 1),
                MembershipType.ACTIVE,
                SwimmerType.COMPETITION,
                List.of()
        );

        assertFalse(member.hasPaid());
    }

}



