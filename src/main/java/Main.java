import domain.Discipline;
import domain.Member;
import domain.MembershipType;
import domain.SwimmerType;
import service.MemberCreation;
import ui.UserInterface;
import java.time.LocalDate;
import java.util.List;
import data.FileHandler;

public class Main {

    public static void main(String[] args) {

        FileHandler fileHandler = new FileHandler();

        List<Member> members = fileHandler.loadMembers();

        fileHandler.loadPayments(members);

        fileHandler.loadTrainingResults(members);

        UserInterface userInterface = new UserInterface(members);

        userInterface.startProgram();
    }
}