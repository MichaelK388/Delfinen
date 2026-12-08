package service;

import domain.Discipline;
import domain.Member;
import domain.MembershipType;
import domain.SwimmerType;
import domain.TrainingResult;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class TopFiveServiceTest {

    @Test //En junior med en registreret træningstid bliver fundet.
    void topFiveJuniorSwimmers() {

        Member member = new Member(
                1,
                "Bella",
                LocalDate.of(2012, 8, 10),
                MembershipType.ACTIVE,
                SwimmerType.COMPETITION,
                new ArrayList<>(List.of(Discipline.CRAWL))
        );
        TrainingResult result = new TrainingResult(
                Discipline.CRAWL,
                LocalDate.of(2026, 11, 15),
                1250
        );
        member.addTrainingResult(result);

        List<Member> members = List.of(member);

        TopFiveService service = new TopFiveService();

        List<TopSwimmer> topFive =
                service.getTopFive(members, Discipline.CRAWL, true);

        assertEquals(1, topFive.size());
        assertEquals("Bella", topFive.get(0).getMember().getName());
        assertEquals(1250,
                topFive.get(0).getResult().getTimeInHundredths());
    }
    @Test //Seniorerne bliver fundet + sorteret med den hurtigste tid først.
    void topFiveSeniorSwimmersSortedByTime() {

        Member henrik = new Member(
                2,
                "Henrik",
                LocalDate.of(2000, 3, 10),
                MembershipType.ACTIVE,
                SwimmerType.COMPETITION,
                new ArrayList<>(List.of(Discipline.CRAWL))
        );
        Member mads = new Member(
                3,
                "Mads",
                LocalDate.of(1995, 6, 15),
                MembershipType.ACTIVE,
                SwimmerType.COMPETITION,
                new ArrayList<>(List.of(Discipline.CRAWL))
        );
        Member linda = new Member(
                4,
                "Linda",
                LocalDate.of(2002, 8, 20),
                MembershipType.ACTIVE,
                SwimmerType.COMPETITION,
                new ArrayList<>(List.of(Discipline.CRAWL))
        );
        henrik.addTrainingResult(new TrainingResult(
                Discipline.CRAWL,
                LocalDate.of(2026, 11, 10),
                1350
        ));
        mads.addTrainingResult(new TrainingResult(
                Discipline.CRAWL,
                LocalDate.of(2026, 11, 12),
                1200
        ));
        linda.addTrainingResult(new TrainingResult(
                Discipline.CRAWL,
                LocalDate.of(2026, 11, 14),
                1500
        ));
        List<Member> members = List.of(henrik, mads, linda);

        TopFiveService service = new TopFiveService();

        List<TopSwimmer> topFive =
                service.getTopFive(members, Discipline.CRAWL, false);

        assertEquals(3, topFive.size());

        assertEquals("Mads", topFive.get(0).getMember().getName());
        assertEquals("Henrik", topFive.get(1).getMember().getName());
        assertEquals("Linda", topFive.get(2).getMember().getName());
    }
    @Test //Motionssvømmere skal sorteres fra, selvom tiden er hurtigere end de andres.
    void getOnlyIncludeCompetitionSwimmers() {

        Member exerciseSwimmer = new Member(
                5,
                "Laura",
                LocalDate.of(2000, 4, 10),
                MembershipType.ACTIVE,
                SwimmerType.EXERCISE,
                new ArrayList<>(List.of(Discipline.CRAWL))
        );
        exerciseSwimmer.addTrainingResult(new TrainingResult(
                Discipline.CRAWL,
                LocalDate.of(2026, 11, 15),
                900
        ));
        List<Member> members = List.of(exerciseSwimmer);

        TopFiveService service = new TopFiveService();

        List<TopSwimmer> topFive =
                service.getTopFive(members, Discipline.CRAWL, false);

        assertEquals(0, topFive.size());
    }
    @Test //Tester at systemet kontrollerer disciplinen og ikke bare tager alle, der har en registreret tid.
    void onlyIncludeSelectedDiscipline() {

        Member swimmer = new Member(
                6,
                "Anders",
                LocalDate.of(2000, 4, 10),
                MembershipType.ACTIVE,
                SwimmerType.COMPETITION,
                new ArrayList<>(List.of(Discipline.BUTTERFLY))
        );
        swimmer.addTrainingResult(new TrainingResult(
                Discipline.CRAWL,
                LocalDate.of(2026, 11, 15),
                900
        ));
        List<Member> members = List.of(swimmer);

        TopFiveService service = new TopFiveService();

        List<TopSwimmer> topFive =
                service.getTopFive(members, Discipline.CRAWL, false);

        assertEquals(0, topFive.size());
    }
    @Test //6. person kommer ikke med i Top 5 + createSenior metode i stedet for new Member(...).
    void returnMaximumFiveSwimmers() {

        Member anna = createSenior(1, "Anna", 1000);
        Member peter = createSenior(2, "Peter", 1100);
        Member mads = createSenior(3, "Mads", 1200);
        Member sofie = createSenior(4, "Sofie", 1300);
        Member laura = createSenior(5, "Laura", 1400);
        Member anders = createSenior(6, "Anders", 1500);

        List<Member> members = List.of(
                anna, peter, mads, sofie, laura, anders
        );

        TopFiveService service = new TopFiveService();

        List<TopSwimmer> topFive =
                service.getTopFive(members, Discipline.CRAWL, false);

        assertEquals(5, topFive.size());

        assertEquals("Anna", topFive.get(0).getMember().getName());
        assertEquals("Peter", topFive.get(1).getMember().getName());
        assertEquals("Mads", topFive.get(2).getMember().getName());
        assertEquals("Sofie", topFive.get(3).getMember().getName());
        assertEquals("Laura", topFive.get(4).getMember().getName());
    }
    private Member createSenior(int number, String name, int time) {

        Member member = new Member(
                number,
                name,
                LocalDate.of(1995, 5, 10),
                MembershipType.ACTIVE,
                SwimmerType.COMPETITION,
                new ArrayList<>(List.of(Discipline.CRAWL))
        );
        member.addTrainingResult(new TrainingResult(
                Discipline.CRAWL,
                LocalDate.of(2026, 11, 15),
                time
        ));
        return member;
    }
    @Test //Svømmerens bedste træningstid + den korrekte dato.
    void useBestTrainingTime() {

        Member peter = createSenior(1, "Peter", 1400);

        peter.addTrainingResult(new TrainingResult(
                Discipline.CRAWL,
                LocalDate.of(2026, 11, 15),
                1200
        ));
        List<Member> members = List.of(peter);

        TopFiveService service = new TopFiveService();

        List<TopSwimmer> topFive =
                service.getTopFive(members, Discipline.CRAWL, false);

        assertEquals(1, topFive.size());

        assertEquals(1200,
                topFive.get(0).getResult().getTimeInHundredths());

        assertEquals(
                LocalDate.of(2026, 11, 15),
                topFive.get(0).getResult().getDate()
        );
    }
    @Test //Kommer ikke med i Top 5 hvis man ikke har en træningstid.
    void excludeSwimmersWithoutTrainingResults() {

        Member peter = new Member(
                1,
                "Peter",
                LocalDate.of(1995, 5, 10),
                MembershipType.ACTIVE,
                SwimmerType.COMPETITION,
                new ArrayList<>(List.of(Discipline.CRAWL))
        );
        List<Member> members = List.of(peter);

        TopFiveService service = new TopFiveService();

        List<TopSwimmer> topFive =
                service.getTopFive(members, Discipline.CRAWL, false);

        assertEquals(0, topFive.size());
    }
    @Test //LocalDate.now().minusYears(18) = fylder 18 i dag = senior.
    void swimmerAt18IsSenior() {

        Member swimmer = new Member(
                1,
                "Emma",
                LocalDate.now().minusYears(18),
                MembershipType.ACTIVE,
                SwimmerType.COMPETITION,
                new ArrayList<>(List.of(Discipline.CRAWL))
        );
        swimmer.addTrainingResult(new TrainingResult(
                Discipline.CRAWL,
                LocalDate.of(2026, 11, 15),
                1200
        ));
        List<Member> members = List.of(swimmer);

        TopFiveService service = new TopFiveService();

        List<TopSwimmer> topFive =
                service.getTopFive(members, Discipline.CRAWL, false);

        assertEquals(1, topFive.size());
        assertEquals("Emma", topFive.get(0).getMember().getName());
    }

}