import java.util.Scanner;

public class Main
{
    public static void main(String[] args)
    {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the person name: ");
        String name = sc.nextLine();
        System.out.println("Enter the speed: ");
        int speed = sc.nextInt();

        SpeedingFines fine = new SpeedingFines(name, speed);
        fine.printFine();

    }
}