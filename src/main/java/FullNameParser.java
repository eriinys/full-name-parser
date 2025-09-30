import java.util.*;

public class FullNameParser {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String fullName = readLine(input);

        int firstSpace = fullName.indexOf(' ');
        int lastSpace = fullName.lastIndexOf(' ');

        String firstName = fullName.substring(0, firstSpace).trim();
        String lastName = fullName.substring(lastSpace + 1).trim();

        String middleName;
        if (firstSpace == lastSpace) {
            middleName = "(none)";
        } else {
            middleName = fullName.substring(firstSpace + 1, lastSpace).trim();
        }

        System.out.printf("First name: %s%n" +
                "Middle name: %s%n" +
                "Last name: %s%n", firstName, middleName, lastName);

        input.close();
    }

    public static String readLine(Scanner in) {
        while (true) {
            System.out.println("Please enter your full name:");
            String fullName = in.nextLine().trim();

            if (fullName.indexOf(' ') != -1) {
                return fullName;
            } else
                System.out.println("Invalid input. Please enter your first, middle last OR first last:");
        }

    }
}
