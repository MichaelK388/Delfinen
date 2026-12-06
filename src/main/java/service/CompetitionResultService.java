package service;

import domain.CompetitionResult;
import domain.Member;

import java.util.List;

public class CompetitionResultService {

    public void registerCompetitionResult(Member member, CompetitionResult result){
        member.addCompetitionResult(result);
    }
    public List<CompetitionResult> getCompetitionResults(Member member) {
        return member.getCompetitionResults();
    }
}
