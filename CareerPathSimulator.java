import java.util.*;

public class CareerPathSimulator {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Your Name: ");
        String name = sc.nextLine();

        System.out.print("Enter Your Skills (comma separated): ");
        String inputSkills = sc.nextLine();

        ArrayList<String> userSkills = new ArrayList<>();

        String[] skills = inputSkills.split(",");
        for (String skill : skills) {
            userSkills.add(skill.trim().toLowerCase());
        }

        System.out.println("\nChoose Career Goal:");
        System.out.println("1. Backend Developer");
        System.out.println("2. Data Scientist");
        System.out.println("3. Cloud Engineer");

        System.out.print("Enter Choice: ");
        int choice = sc.nextInt();

        String career = "";
        ArrayList<String> requiredSkills = new ArrayList<>();

        switch (choice) {

            case 1:
                career = "Backend Developer";
                requiredSkills.add("java");
                requiredSkills.add("spring boot");
                requiredSkills.add("mysql");
                requiredSkills.add("docker");
                requiredSkills.add("aws");
                break;

            case 2:
                career = "Data Scientist";
                requiredSkills.add("python");
                requiredSkills.add("machine learning");
                requiredSkills.add("sql");
                requiredSkills.add("statistics");
                break;

            case 3:
                career = "Cloud Engineer";
                requiredSkills.add("linux");
                requiredSkills.add("aws");
                requiredSkills.add("docker");
                requiredSkills.add("kubernetes");
                break;

            default:
                System.out.println("Invalid Choice");
                return;
        }

        ArrayList<String> missingSkills = new ArrayList<>();

        for (String skill : requiredSkills) {
            if (!userSkills.contains(skill)) {
                missingSkills.add(skill);
            }
        }

        System.out.println("\n===== CAREER REPORT =====");
        System.out.println("Name: " + name);
        System.out.println("Career Goal: " + career);

        System.out.println("\nYour Skills:");
        for (String skill : userSkills) {
            System.out.println("- " + skill);
        }

        System.out.println("\nMissing Skills:");
        if (missingSkills.isEmpty()) {
            System.out.println("You already have all required skills!");
        } else {
            for (String skill : missingSkills) {
                System.out.println("- " + skill);
            }
        }

        sc.close();
    }
}