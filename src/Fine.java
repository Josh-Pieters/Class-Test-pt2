public abstract class Fine implements iFine
{
    String citizenName;
    int speed;
    double finePayable;

    public Fine(String citizenName, int speed)
    {
        this.citizenName = citizenName;
        this.speed = speed;
    }

    public String getCitizenName()
    {
        return citizenName;
    }

    public int getSpeed()
    {
        return speed;
    }

    public double calculateFine()
    {
        if (speed >= 120)
        {
            finePayable = speed * 10.20;
        }
        else
        {
            System.out.println("No fine");
        }
        return (double)finePayable;
    }

    public double getFinePayable()
    {
        return finePayable;
    }





}
