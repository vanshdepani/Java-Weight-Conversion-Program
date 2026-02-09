import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        // Weight conversion program

        Scanner sc = new Scanner(System.in);

        int option;
        double value;
        double result;

        System.out.println("Welcome to the Weight Conversion Program!");

        do {
            System.out.println(
                    "Select the option:~ \n1.Convert Pounds(lbs) to Kilograms(kgs) \n2.Convert Kilograms(kgs) to Pounds(lbs) \n3.Exit");
            System.out.print("Your choice: ");
            option = sc.nextInt();

            if (option == 1) {
                System.out.print("Enter the weight in Pound(lbs) : ");
                value = sc.nextDouble();

                result = 0.454 * value;

                System.out.printf("The weight in Kilogram(kgs) is %.2fkgs\n\n", result);
            } else if (option == 2) {
                System.out.print("Enter the weight in Kilogram(kgs) : ");
                value = sc.nextDouble();

                result = 2.205 * value;

                System.out.printf("The weight in Pound(lbs) is %.2flbs\n\n", result);
            } else if (option == 3) {
                System.out.print("Thank you using our Weight conversion!\n\n");
            } else {
                System.out.print("Enter a valid option!\n\n");
            }
        } while (option != 3);

        sc.close();
    }
}