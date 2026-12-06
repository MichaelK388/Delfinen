package ui;

import java.time.LocalDate;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
import domain.Member;
import domain.MembershipType;
import domain.SwimmerType;
import service.PaymentService;
import domain.TrainingResult;
import domain.CompetitionResult;

public class UserInterface {

    private Scanner scanner;
    private List<Member> members;

    // Constructor fra master
    public UserInterface() {
        scanner = new Scanner(System.in);
        members = new ArrayList<>();
    }

    // Constructor fra US2
    public UserInterface(List<Member> members) {
        scanner = new Scanner(System.in);
        this.members = members;
    }

    public void startProgram() {
        boolean running = true;

        while (running) {
            printMenu();

            int choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {
                case 1:
                    System.out.println("Opret medlem");
                    break;

                case 2:
                    showAllMembers();
                    break;
                case 3:
                    showJuniorTeam(members);
                    break;

                case 4:
                    showSeniorTeam(members);
                    break;
                case 5:
                    showTotalMembershipFee(members);
                    break;
                case 6:
                    showMembersInArrears(members);
                    break;
                case 7:
                    showTrainingResults();
                    break;

                case 8:
                    showCompetitionResults();
                    break;


                case 0:
                    System.out.println("Program afsluttes...");
                    running = false;
                    break;



                default:
                    System.out.println("Ugyldigt valg");
            }
        }
    }

    private void showAllMembers() {

        System.out.println("\n===== MEDLEMSOVERSIGT =====");

        if (members.isEmpty()) {
            System.out.println("Der er ingen medlemmer registreret.");
            return;
        }

        for (Member member : members) {
            System.out.println("Medlemsnummer: " + member.getMemberNumber());
            System.out.println("Navn:          " + member.getName());
            System.out.println("Fødselsdato:   " + member.getBirthDate());

            int age = member.getAge(LocalDate.now());
            System.out.println("Alder:         " + age);

            String memberCategory;

            if (age < 18) {
                memberCategory = "Junior";
            } else {
                memberCategory = "Senior";
            }

            System.out.println("Medlemstype:   " + memberCategory);

            String activity;

            if (member.getMembershipType() == MembershipType.PASSIVE) {
                activity = "Passivt medlem";
            } else if (member.getSwimmerType() == SwimmerType.EXERCISE) {
                activity = "Motionssvømmer";
            } else {
                activity = "Konkurrencesvømmer";
            }

            System.out.println("Aktivitetsform: " + activity);
            System.out.println("Medlemsform:   " + member.getMembershipType());
            System.out.println("Svømmetype:    " + member.getSwimmerType());
            System.out.println("Discipliner:   " + member.getDisciplines());
            System.out.println("----------------------------");
        }

        System.out.println("Antal medlemmer: " + members.size());
    }

    private void printMenu() {
        System.out.println();
        System.out.println("=== MENU ===");
        System.out.println("1.Opret medlem");
        System.out.println("2.Vis alle medlemmer");
        System.out.println("3.Vis juniorhold");
        System.out.println("4.Vis seniorhold");
        System.out.println("5.Se samlet kontingentindtægt");
        System.out.println("6.Vis Medlemmer i restance");
        System.out.println("7.Se træningsresultater");
        System.out.println("8.Se stævneresultater");
        System.out.println("0.Afslut");
        System.out.print("Vælg: ");
    }

    public void showTotalMembershipFee(List<Member> members) {

        PaymentService paymentService = new PaymentService();

        double total =
                paymentService.calculateTotalMembershipFee(members);

        System.out.println("Samlet forventet kontingentindtægt: "
                + total + " kr.");
    }

    public void showMembersInArrears(List<Member> members) {
        System.out.println("=== Medlemmer i restance ===");

        boolean foundMembers = false;

        for (Member member : members) {
            if (!member.hasPaid()) {
                double amountOwed =
                        member.calculateMembershipFee(LocalDate.now());

                System.out.println(member.getName()
                        + " skylder " + amountOwed + " kr.");

                foundMembers = true;
            }
        }

        if (!foundMembers) {
            System.out.println("Ingen medlemmer er i restance");
        }
    }
    public void showJuniorTeam(List<Member> members) {

        System.out.println("=== Juniorhold ===");

        boolean found = false;

        for (Member member : members) {

            if (member.getSwimmerType() == SwimmerType.COMPETITION
                    && member.getAge(LocalDate.now()) < 18) {

                System.out.println("Navn: " + member.getName());
                System.out.println("Discipliner: " + member.getDisciplines());
                System.out.println();

                found = true;
            }
        }

        if (!found) {
            System.out.println("Ingen juniorsvømmere fundet.");
        }
    }
    public void showSeniorTeam(List<Member> members) {

        System.out.println("=== Seniorhold ===");

        boolean found = false;

        for (Member member : members) {

            if (member.getSwimmerType() == SwimmerType.COMPETITION
                    && member.getAge(LocalDate.now()) >= 18) {

                System.out.println("Navn: " + member.getName());
                System.out.println("Discipliner: " + member.getDisciplines());
                System.out.println();

                found = true;
            }
        }

        if (!found) {
            System.out.println("Ingen seniorsvømmere fundet.");
        }
    }
    private void showTrainingResults() {

        System.out.print("Indtast medlemsnummer: ");
        int memberNumber = scanner.nextInt();
        scanner.nextLine();

        PaymentService paymentService = new PaymentService();

        Member member =
                paymentService.findMemberByNumber(members, memberNumber);
        if (member == null) {
            System.out.println("Medlem ikke fundet.");
            return;
        }
        for (TrainingResult result : member.getTrainingResults()) {
            System.out.println("Disciplin: " + result.getDiscipline() + ", Dato: " + result.getDate() + ", Tid: " + result.getTimeInHundredths()
            );
        }
    }
    private void showCompetitionResults() {

        System.out.print("Indtast medlemsnummer: ");
        int memberNumber = scanner.nextInt();
        scanner.nextLine();

        PaymentService paymentService = new PaymentService();

        Member member = paymentService.findMemberByNumber(members, memberNumber);

        if (member == null) {
            System.out.println("Medlem ikke fundet.");
            return;
        }

        for (CompetitionResult result : member.getCompetitionResults()) {
            System.out.println("Stævne: " + result.getCompetitionName() + ", Dato: " + result.getDate() + ", Disciplin: " + result.getDiscipline() + ", Placering: " + result.getPlacement() + ", Tid: " + result.getTime());
        }
    }
}