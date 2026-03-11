import java.util.Scanner;

public class income {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double salary, bonus, income;

        // Taking input
        System.out.print("Enter Salary: ");
        salary = sc.nextDouble();

        System.out.print("Enter Bonus: ");
        bonus = sc.nextDouble();

        // Calculating total income
        income = salary + bonus;

        // Printing result
        System.out.println("The salary is INR " + salary + " and bonus is INR " + bonus + 
                           ". Hence Total Income is INR " + income);
    }
}