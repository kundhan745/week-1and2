import java.util.Scanner;

public class area {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        double base, height;

        System.out.print("Enter base in cm: ");
        base = input.nextDouble();

        System.out.print("Enter height in cm: ");
        height = input.nextDouble();

        double areaCm = 0.5 * base * height;

        // 1 inch = 2.54 cm → 1 sq inch = 6.4516 sq cm
        double areaInches = areaCm / 6.4516;

        System.out.println("The Area of the triangle in sq in is " 
                + areaInches + " and sq cm is " + areaCm);
    }
}