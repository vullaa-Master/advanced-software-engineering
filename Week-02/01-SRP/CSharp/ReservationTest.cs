public static class ReservationTest
{
    static void Check(bool ok, string field)
    {
        if (!ok) throw new Exception(field);
    }

    public static void Run()
    {
        var course = new Course("Java Advanced", 10000, 1);
        var service = new ReservationService(course);
        Check(service.Reserve(new Student("Vullnet", "STUDENT")) == "CONFIRMED", "Vullnet");
        Check(course.Seats == 0, "Kapaciteti");
        Check(service.Reserve(new Student("Ben", "STANDARD")) == "FULL", "Ben");
        Check(course.Seats == 0 && service.Rows.Count == 1, "Rezervimet");
        var r = service.Rows[0];
        Check(r.Student == "Vullnet" && r.Course == course.Title && r.Cents == 9000, "Rezervimi");
        Check(service.Charges.SequenceEqual(new[] { 9000 }), "Pagesat");
        Check(service.Messages.SequenceEqual(new[] { "Vullnet, Java Advanced u konfirmua për 90,00 €" }), "SMS");
        Console.WriteLine("OK");
    }
}
