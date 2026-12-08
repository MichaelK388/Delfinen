package data;
import domain.Member;
import domain.Discipline;
import domain.MembershipType;
import domain.SwimmerType;
import domain.TrainingResult;

import java.io.*;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class FileHandler {

    private static final String FILE_NAME = "members.csv";

    public void saveMember(Member member) {

        File file = new File(FILE_NAME);
        boolean newFile = !file.exists() || file.length() == 0;

        try {
            if (!newFile && file.length() > 0) {
                try (RandomAccessFile raf = new RandomAccessFile(file, "r")) {
                    raf.seek(file.length() - 1);
                    int lastCharacter = raf.read();

                    if (lastCharacter != '\n') {
                        try (FileWriter fixWriter = new FileWriter(file, true)) {
                            fixWriter.write(System.lineSeparator());
                        }
                    }
                }
            }
            try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME, true))) {

                if (newFile) {
                    writer.println("memberNumber;name;birthDate;membershipType;swimmerType;disciplines");
                }
                writer.println(
                        member.getMemberNumber() + ";" +
                                member.getName() + ";" +
                                member.getBirthDate() + ";" +
                                member.getMembershipType() + ";" +
                                member.getSwimmerType() + ";" +
                                member.getDisciplines()
                );
            }
        } catch (IOException e) {
            System.out.println("Fejl ved gemning: " + e.getMessage());
        }
    }
    public void savePayment(Member member) {

        String fileName = "payments.csv";

        File file = new File(fileName);
        boolean writeHeader = !file.exists() || file.length() == 0;

        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName, true))) {

            if (writeHeader) {
                writer.println("memberNumber;year;paid");
            }

            writer.println(
                    member.getMemberNumber() + ";" +
                            "2026" + ";" +
                            member.hasPaid()
            );

        } catch (IOException e) {
            System.out.println("Fejl ved gemning: " + e.getMessage());
        }
    }
    public List<Member> loadMembers() {

        List<Member> members = new ArrayList<>();

        try (BufferedReader reader = new BufferedReader(new FileReader(FILE_NAME))) {

            reader.readLine(); // spring header over

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(";");

                int memberNumber = Integer.parseInt(data[0]);
                String name = data[1];
                LocalDate birthDate = LocalDate.parse(data[2]);

                MembershipType membershipType =
                        MembershipType.valueOf(data[3]);

                SwimmerType swimmerType =
                        SwimmerType.valueOf(data[4]);

                List<Discipline> disciplines = new ArrayList<>();

                String disciplineText = data[5].trim(); //læser kolonne 5, som er discipliner

                if (!disciplineText.equals("[]")) {

                    String[] disciplineNames = disciplineText
                            .substring(1, disciplineText.length() - 1) //fjerner de her: []
                            .split(", "); //deler discipliner med komma og mellemrum
                                                //dvs. [CRAWL, BUTTERFLY] bliver nu læst som CRAWL, BUTTERFLY

                    for (String disciplineName : disciplineNames) {
                        disciplines.add(Discipline.valueOf(disciplineName));
                    }
                }
                Member member = new Member(
                        memberNumber,       //kolonne 0
                        name,               //kolonne 1
                        birthDate,          //kolonne 2
                        membershipType,     //kolonne 3
                        swimmerType,        //kolonne 4
                        disciplines         //kolonne 5
                );

                members.add(member);
            }

        } catch (IOException e) {
            System.out.println("Fejl ved indlæsning: " + e.getMessage());
        }

        return members;
    }
    public void loadPayments(List<Member> members) {

        try (BufferedReader reader =
                     new BufferedReader(new FileReader("payments.csv"))) {

            reader.readLine(); // spring header over

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(";");

                int memberNumber =
                        Integer.parseInt(data[0]);

                boolean paid =
                        Boolean.parseBoolean(data[2]);

                for (Member member : members) {

                    if (member.getMemberNumber() == memberNumber) {

                        member.setHasPaid(paid);
                        break;
                    }
                }
            }

        } catch (IOException e) {
            System.out.println("Fejl ved indlæsning af betalinger: "
                    + e.getMessage());
        }
    }
    public void saveTrainingResult(Member member, TrainingResult result) {

        String fileName = "results.csv";

        File file = new File(fileName);
        boolean writeHeader = !file.exists() || file.length() == 0;

        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName, true))) {

            if (writeHeader) {
                writer.println("memberNumber;discipline;date;timeInHundredths");
            }

            writer.println(
                    member.getMemberNumber() + ";" +
                            result.getDiscipline() + ";" +
                            result.getDate() + ";" +
                            result.getTimeInHundredths());

        } catch (IOException e) {
            System.out.println("Fejl ved gemning: " + e.getMessage());
        }
    }
    public void loadTrainingResults(List<Member> members) {

        try (BufferedReader reader =
                     new BufferedReader(new FileReader("results.csv"))) {

            reader.readLine(); // spring header over

            String line;

            while ((line = reader.readLine()) != null) {

                String[] data = line.split(";");

                int memberNumber =
                        Integer.parseInt(data[0]);

                Discipline discipline =
                        Discipline.valueOf(data[1]);

                LocalDate date =
                        LocalDate.parse(data[2]);

                int timeInHundredths =
                        Integer.parseInt(data[3]);

                TrainingResult result =
                        new TrainingResult(
                                discipline,
                                date,
                                timeInHundredths);

                for (Member member : members) {

                    if (member.getMemberNumber() == memberNumber) {

                        member.addTrainingResult(result);
                        break;
                    }
                }
            }

        } catch (IOException e) {
            System.out.println(
                    "Fejl ved indlæsning af resultater: "
                            + e.getMessage());
        }
    }


}