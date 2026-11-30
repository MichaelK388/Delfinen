package service;

import domain.Member;

import java.time.LocalDate;
import java.util.List;

public class PaymentService {

    public Member findMemberByNumber(List<Member> members, int memberNumber){

        for (Member member : members){
            if (member.getMemberNumber() == memberNumber){
                return member;
            }
        }
        return null;
    }

    public boolean registerPayment(List<Member> members, int memberNumber){

        Member member = findMemberByNumber(members, memberNumber);

        if (member != null){
            member.setHasPaid(true);
            return true;
        }
        return false;
    }
    public double calculateTotalMembershipFee(List<Member> members) {
        double total = 0;
        for (Member member : members){
            total += member.calculateMembershipFee(LocalDate.now());

        }
        return total;
    }
}
