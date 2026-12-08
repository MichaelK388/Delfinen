package service;

import domain.Member;
import domain.TrainingResult;

public class TopSwimmer {

    private Member member;
    private TrainingResult result;

    public TopSwimmer(Member member, TrainingResult result) {
        this.member = member;
        this.result = result;
    }
    public Member getMember() {
        return member;
    }
    public TrainingResult getResult() {
        return result;
    }
}