import java.util.Scanner;

public class DiseaseAnalysis {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.println("===== DISEASE ANALYSIS SYSTEM =====");

        System.out.print("Enter patient name: ");
        String name = sc.nextLine();

        System.out.print("Do you have fever? (yes/no): ");
        String fever = sc.nextLine();

        System.out.print("Do you have cough? (yes/no): ");
        String cough = sc.nextLine();

        System.out.print("Do you have headache? (yes/no): ");
        String headache = sc.nextLine();

        System.out.print("Do you have body pain? (yes/no): ");
        String bodyPain = sc.nextLine();

        System.out.println("\n===== ANALYSIS RESULT =====");
        System.out.println("Patient Name: " + name);

        if (fever.equalsIgnoreCase("yes") &&
            cough.equalsIgnoreCase("yes")) {

            System.out.println("Possible condition: Flu-like illness");

        } else if (fever.equalsIgnoreCase("yes") &&
                   bodyPain.equalsIgnoreCase("yes")) {

            System.out.println("Possible condition: Viral illness");

        } else if (headache.equalsIgnoreCase("yes") &&
                   fever.equalsIgnoreCase("no")) {

            System.out.println("Possible condition: Headache");

        } else if (cough.equalsIgnoreCase("yes")) {

            System.out.println("Possible condition: Respiratory irritation");

        } else {

            System.out.println("No matching condition found.");
        }

        System.out.println("\nPlease consult a doctor for diagnosis.");

        sc.close();
    }
}
