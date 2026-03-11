import java.util.Scanner;

public class cel {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double fahrenheit, celsiusResult;

        // Taking input
        System.out.print("Enter temperature in Fahrenheit: ");
        fahrenheit = sc.nextDouble();

        // Conversion formula
        celsiusResult = (fahrenheit - 32) * 5 / 9;

        // Output
        System.out.println("The " + fahrenheit + " fahrenheit is " + celsiusResult + " celsius");
    }
}