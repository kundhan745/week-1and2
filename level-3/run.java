import java.util.Scanner;

public class run {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double side1, side2, side3;
        double perimeter, rounds;

        // Taking inputs
        System.out.print("Enter side1 in meters: ");
        side1 = sc.nextDouble();

        System.out.print("Enter side2 in meters: ");
        side2 = sc.nextDouble();

        System.out.print("Enter side3 in meters: ");
        side3 = sc.nextDouble();

        // Perimeter of triangle
        perimeter = side1 + side2 + side3;

        // Total distance = 5 km = 5000 meters
        rounds = 5000 / perimeter;

        // Output
        System.out.println("The total number of rounds the athlete will run is " + rounds + " to complete 5 km");
    }
}