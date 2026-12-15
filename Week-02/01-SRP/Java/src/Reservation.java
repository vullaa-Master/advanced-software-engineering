public final class Reservation {
    public final String student;
    public final String course;
    public final int cents;

    public Reservation(String student, String course, int cents) {
        this.student = student;
        this.course = course;
        this.cents = cents;
    }
}
