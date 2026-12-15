public class ReservationService
{
    private readonly Course course;
    public List<int> Charges { get; } = new();
    public List<Reservation> Rows { get; } = new();
    public List<string> Messages { get; } = new();

    public ReservationService(Course course)
    {
        this.course = course;
    }

    public string Reserve(Student student)
    {
        if (course.Seats <= 0) return "FULL";
        int fee = course.Fee;
        int total = student.Plan == "STUDENT" ? (int)(fee * 90L / 100) : fee;
        Charges.Add(total);
        course.Seats--;
        Rows.Add(new Reservation(student.Name, course.Title, total));
        string price = $"{total / 100},{total % 100:D2} €";
        Messages.Add($"{student.Name}, {course.Title} u konfirmua për {price}");
        return "CONFIRMED";
    }
}
