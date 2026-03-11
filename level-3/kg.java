import java.util.Scanner;

public class kg {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double weightPound, weightKg;

        // Taking input
        System.out.print("Enter weight in pounds: ");
        weightPound = sc.nextDouble();

        // Conversion
        weightKg = weightPound / 2.2;

        // Output
        System.out.println("The weight of the person in pound is " 
                + weightPound + " and in kg is " + weightKg);
    }
}