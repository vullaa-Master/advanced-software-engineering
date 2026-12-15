public class PricingService
{
    public int Price(string plan, int fee)
    {
        if (plan == "STUDENT")
            return (int)(fee * 90L / 100);
        if (plan == "PROFESSOR")
            return (int)(fee * 80L / 100);
        if (plan == "ALUMNI")
            return (int)(fee * 85L / 100);
        return fee;
    }
}
