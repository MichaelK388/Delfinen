package ui;

import java.time.LocalDate;
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;

import data.FileHandler;
import domain.Member;
import domain.MembershipType;
import domain.SwimmerType;
import domain.Discipline;
import service.PaymentService;
import service.TopFiveService;
import service.TopSwimmer;
import service.MemberCreation;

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
                    createMember();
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
                    showTopFive();
                    break;
                case 8:
                    registerPayment();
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
        System.out.println("7.Vis Top 5 svømmere");
        System.out.println("8.Registrer betaling");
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
    private void showTopFive() {

        System.out.println("=== TOP 5 SVØMMERE ===");

        System.out.println("Vælg disciplin:");
        System.out.println("1. Crawl");
        System.out.println("2. Rygcrawl");
        System.out.println("3. Brystsvømning");
        System.out.println("4. Butterfly");

        System.out.print("Vælg: ");
        int disciplineChoice = scanner.nextInt();
        scanner.nextLine();

        Discipline discipline;

        switch (disciplineChoice) {
            case 1:
                discipline = Discipline.CRAWL;
                break;
            case 2:
                discipline = Discipline.BACKSTROKE;
                break;
            case 3:
                discipline = Discipline.BREASTSTROKE;
                break;
            case 4:
                discipline = Discipline.BUTTERFLY;
                break;
            default:
                System.out.println("Ugyldigt valg.");
                return;
        }
        System.out.println("Vil du se juniorer eller seniorer?");
        System.out.println("1. Juniorer");
        System.out.println("2. Seniorer");
        System.out.print("Vælg: ");

        int ageChoice = scanner.nextInt();
        scanner.nextLine();

        boolean junior;

        if (ageChoice == 1) {
            junior = true;
        } else if (ageChoice == 2) {
            junior = false;
        } else {
            System.out.println("Ugyldigt valg.");
            return;
        }
        TopFiveService service = new TopFiveService();

        List<TopSwimmer> topFive =
                service.getTopFive(members, discipline, junior);

        System.out.println("=== RESULTAT ===");

        for (TopSwimmer swimmer : topFive) {
            System.out.println(
                    swimmer.getMember().getName()
                            + " - "
                            + swimmer.getResult().getTimeInHundredths()
                            + " - "
                            + swimmer.getResult().getDate()
            );
        }
        if (topFive.isEmpty()) {
            System.out.println("Ingen svømmere fundet.");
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
    private void registerPayment() {

        System.out.print("Indtast medlemsnummer: ");
        int memberNumber = scanner.nextInt();
        scanner.nextLine();

        PaymentService paymentService = new PaymentService();

        boolean success =
                paymentService.registerPayment(
                        members,
                        memberNumber);

        if (success) {

            Member member =
                    paymentService.findMemberByNumber(
                            members,
                            memberNumber);

            FileHandler fileHandler = new FileHandler();
            fileHandler.savePayment(member);

            System.out.println("Betaling registreret.");

        } else {

            System.out.println("Medlem ikke fundet.");
        }
    }
    private void createMember() {
        System.out.println("Opret medlem");

        System.out.println("Indtast navn:");
        String name = scanner.nextLine();

        System.out.println("Indtast fødselsdato (yyyy-mm-dd):");
        LocalDate birthDate = LocalDate.parse(scanner.nextLine());

        System.out.println("Vælg medlemskab:");
        System.out.println("1. ACTIVE");
        System.out.println("2. PASSIVE");

        int membershipChoice = scanner.nextInt();
        scanner.nextLine();

        MembershipType membershipType;

        if (membershipChoice == 1) {
            membershipType = MembershipType.ACTIVE;
        } else {
            membershipType = MembershipType.PASSIVE;
        }

        System.out.println("Vælg svømmetype:");
        System.out.println("1. COMPETITION");
        System.out.println("2. EXERCISE");

        int swimmerChoice = scanner.nextInt();
        scanner.nextLine();

        SwimmerType swimmerType;

        if (swimmerChoice == 1) {
            swimmerType = SwimmerType.COMPETITION;
        } else {
            swimmerType = SwimmerType.EXERCISE;
        }

        List<Discipline> disciplines = new ArrayList<>();

        if (swimmerType == SwimmerType.COMPETITION) {
            System.out.println("Vælg disciplin:");
            System.out.println("1. CRAWL");
            System.out.println("2. BACKSTROKE");
            System.out.println("3. BREASTSTROKE");
            System.out.println("4. BUTTERFLY");

            int disciplineChoice = scanner.nextInt();
            scanner.nextLine();

            if (disciplineChoice == 1) {
                disciplines.add(Discipline.CRAWL);
            } else if (disciplineChoice == 2) {
                disciplines.add(Discipline.BACKSTROKE);
            } else if (disciplineChoice == 3) {
                disciplines.add(Discipline.BREASTSTROKE);
            } else if (disciplineChoice == 4) {
                disciplines.add(Discipline.BUTTERFLY);
            }
        }
        MemberCreation memberCreation = new MemberCreation(members);

        Member member = memberCreation.createMember(
                name,
                birthDate,
                membershipType,
                swimmerType,
                disciplines
        );
        members.add(member);

        FileHandler fileHandler = new FileHandler();
        fileHandler.saveMember(member);

        System.out.println("Medlem oprettet med medlemsnummer: "
                + member.getMemberNumber());
    }
}