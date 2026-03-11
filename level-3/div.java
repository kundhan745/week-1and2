import java.util.Scanner;

public class div {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int numberOfChocolates, numberOfChildren;
        int chocolatesEach, remainingChocolates;

        // Taking inputs
        System.out.print("Enter number of chocolates: ");
        numberOfChocolates = sc.nextInt();

        System.out.print("Enter number of children: ");
        numberOfChildren = sc.nextInt();

        // Calculations
        chocolatesEach = numberOfChocolates / numberOfChildren;
        remainingChocolates = numberOfChocolates % numberOfChildren;

        // Output
        System.out.println("The number of chocolates each child gets is " 
                + chocolatesEach + " and the number of remaining chocolates are " 
                + remainingChocolates);
    }
}