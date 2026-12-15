public class Course
{
    public string Title { get; }
    public int Fee { get; }
    public int Seats { get; set; }

    public Course(string title, int fee, int seats)
    {
        Title = title;
        Fee = fee;
        Seats = seats;
    }
}
