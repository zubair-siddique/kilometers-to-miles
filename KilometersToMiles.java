import java.util.Scanner;

public class KilometersToMiles {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter distance in kilometers:");
        double kilom = sc.nextDouble();

        double miles = kilom * 0.621371;
        System.out.println("Kilometers to miles is: " + miles);

        sc.close();
    }
}
