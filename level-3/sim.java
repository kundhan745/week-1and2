import java.util.Scanner;

public class sim {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double principal, rate, time, simpleInterest;

        // Taking inputs
        System.out.print("Enter Principal: ");
        principal = sc.nextDouble();

        System.out.print("Enter Rate of Interest: ");
        rate = sc.nextDouble();

        System.out.print("Enter Time: ");
        time = sc.nextDouble();

        // Formula
        simpleInterest = (principal * rate * time) / 100;

        // Output
        System.out.println("The Simple Interest is " + simpleInterest +
                " for Principal " + principal +
                ", Rate of Interest " + rate +
                " and Time " + time);
    }
}