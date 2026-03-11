import java.util.Scanner;

public class weight {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double weightPounds, weightKg;

        // Taking input
        System.out.print("Enter weight in pounds: ");
        weightPounds = sc.nextDouble();

        // Conversion (1 pound = 2.2 kg according to hint)
        weightKg = weightPounds / 2.2;

        // Output
        System.out.println("The weight of the person in pounds is " 
                + weightPounds + " and in kg is " + weightKg);
    }
}