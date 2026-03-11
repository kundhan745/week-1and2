import java.util.Scanner;

public class travel {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String name, fromCity, viaCity, toCity;
        double fromToVia, viaToFinalCity;
        double timeFromToVia, timeViaToFinalCity;

        // Taking user inputs
        System.out.print("Enter Name: ");
        name = sc.nextLine();

        System.out.print("Enter From City: ");
        fromCity = sc.nextLine();

        System.out.print("Enter Via City: ");
        viaCity = sc.nextLine();

        System.out.print("Enter Final City: ");
        toCity = sc.nextLine();

        System.out.print("Enter Distance from FromCity to ViaCity (in km): ");
        fromToVia = sc.nextDouble();

        System.out.print("Enter Distance from ViaCity to FinalCity (in km): ");
        viaToFinalCity = sc.nextDouble();

        System.out.print("Enter Time from FromCity to ViaCity (in minutes): ");
        timeFromToVia = sc.nextDouble();

        System.out.print("Enter Time from ViaCity to FinalCity (in minutes): ");
        timeViaToFinalCity = sc.nextDouble();

        // Calculations
        double totalDistance = fromToVia + viaToFinalCity;
        double totalTime = timeFromToVia + timeViaToFinalCity;

        // Output
        System.out.println("The Total Distance travelled by " + name + " from " + fromCity +
                " to " + toCity + " via " + viaCity + " is " + totalDistance +
                " km and the Total Time taken is " + totalTime + " minutes");
    }
}