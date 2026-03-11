import java.util.Scanner;

public class temp {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);

        double celsius, fahrenheitResult;

        // Taking input
        System.out.print("Enter temperature in Celsius: ");
        celsius = sc.nextDouble();

        // Conversion formula
        fahrenheitResult = (celsius * 9/5) + 32;

        // Output
        System.out.println("The " + celsius + " celsius is " + fahrenheitResult + " fahrenheit");
    }
}