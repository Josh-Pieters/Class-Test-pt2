public class SpeedingFines extends Fine
{

    public SpeedingFines(String citizenName, int speed)
    {
        super(citizenName, speed);
    }

    @Override
    public void printFine()
    {
        System.out.println("*************************************");
        System.out.println("PERSON: " + getCitizenName());
        System.out.println("SPEED: " + getSpeed() + "km");
        System.out.println("FINE PAYABLE: R " + calculateFine());
        System.out.println("*************************************");
    }
}
