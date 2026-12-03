package service;

import domain.Discipline;
import domain.Member;
import domain.SwimmerType;
import domain.TrainingResult;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class TopFiveService {

    public List<TopSwimmer> getTopFive(
            List<Member> members,
            Discipline discipline,
            boolean junior) {

        List<TopSwimmer> results = new ArrayList<>();

        for (Member member : members) {

            if (member.getSwimmerType() != SwimmerType.COMPETITION) {
                continue;
            }
            if (!member.getDisciplines().contains(discipline)) {
                continue;
            }
            int age = member.getAge(LocalDate.now());

            if (junior && age >= 18) {
                continue;
            }
            if (!junior && age < 18) {
                continue;
            }
            TrainingResult bestResult =
                    member.getBestTrainingResult(discipline);

            if (bestResult != null) {
                results.add(new TopSwimmer(member, bestResult));
            }
        }
        results.sort(
                Comparator.comparingInt(
                        swimmer -> swimmer.getResult().getTimeInHundredths()
                )
        );
        return results.stream()
                .limit(5)
                .toList();
    }
}