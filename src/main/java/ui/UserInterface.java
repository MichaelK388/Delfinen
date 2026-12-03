package ui;

import java.time.LocalDate;
import java.util.Scanner;
import domain.Member;
import service.MemberCreation;
import service.PaymentService;
import java.util.List;
import java.util.ArrayList;
import domain.SwimmerType;


public class UserInterface {

    private Scanner scanner;
    private List<Member> members;

    public UserInterface() {
        scanner = new Scanner(System.in);
        members = new ArrayList<>();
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
                    System.out.println("Vis alle medlemmer");
                    break;

                case 3:
                    showJuniorTeam(members);
                break;

                case 4:
                showSeniorTeam(members);
                break;

                case 0:
                    System.out.println("Program afsluttes...");
                    running = false;
                    break;

                case 5:
                    showTotalMembershipFee(members);
                    break;
                case 6:
                    showMembersInArrears(members);
                    break;

                default:
                    System.out.println("Ugyldigt valg");
            }
        }
    }

    private void printMenu() {
        System.out.println();
        System.out.println("=== MENU ===");
        System.out.println("1.Opret medlem");
        System.out.println("2.Vis alle medlemmer");
        System.out.println("3.Vis juniorhold");
        System.out.println("4.Vis seniorhold");
        System.out.println("3.Se samlet kontingentindtægt");
        System.out.println("4.Vis Medlemmer i restance");
        System.out.println("0.Afslut");
        System.out.print("Vælg: ");
    }

    public void showTotalMembershipFee(List<Member> members) {

        PaymentService paymentService = new PaymentService();

        double total =
                paymentService.calculateTotalMembershipFee(members);

        System.out.println("Samlet forventet kontingentindtægt: " + total + " kr.");
    }
    public void showMembersInArrears(List<Member> members) {
        System.out.println("=== Medlemmer i restance ===");
        boolean foundMembers = false;
        for (Member member : members) {
            if (!member.hasPaid()) {
                double amountOwed = member.calculateMembershipFee(LocalDate.now());
                System.out.println(member.getName() + " skylder " + amountOwed + " kr.");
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
}