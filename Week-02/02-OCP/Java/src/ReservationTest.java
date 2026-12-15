import java.util.List;

public class ReservationTest {
    static void check(boolean ok, String field) {
        if (!ok) throw new AssertionError(field);
    }

    static void studentThenStandardIsFull() {
        Course course = new Course("Java Advanced", 10000, 1);
        ReservationService service = new ReservationService(course);
        check(service.reserve(new Student("Vullnet", "STUDENT")).equals("CONFIRMED"), "Vullnet");
        check(course.seats == 0, "Kapaciteti");
        check(service.reserve(new Student("Ben", "STANDARD")).equals("FULL"), "Ben");
        check(course.seats == 0 && service.rows.size() == 1, "Rezervimet");
        Reservation r = service.rows.get(0);
        check(r.student.equals("Vullnet") && r.course.equals(course.title) && r.cents == 9000, "Rezervimi");
        check(service.charges.equals(List.of(9000)), "Pagesat");
        check(service.messages.equals(List.of("Vullnet, Java Advanced u konfirmua për 90,00 €")), "SMS");
    }

    static void staffReservesNewCourse() {
        Course course = new Course("Java Advanced", 10000, 1);
        ReservationService service = new ReservationService(course);
        check(service.reserve(new Student("Drita", "STAFF")).equals("CONFIRMED"), "STAFF: rezultati");
        check(course.seats == 0, "STAFF: kapaciteti");
        Reservation r = service.rows.get(0);
        check(r.student.equals("Drita") && r.cents == 7500, "STAFF: çmimi i ruajtur");
        check(service.charges.equals(List.of(7500)), "STAFF: pagesa");
        check(service.messages.equals(List.of("Drita, Java Advanced u konfirmua për 75,00 €")), "STAFF: mesazhi");
    }

    public static void main(String[] args) {
        studentThenStandardIsFull();
        staffReservesNewCourse();
        System.out.println("OK");
    }
}
