import java.util.List;

public class ReservationTest {
    static void check(boolean ok, String field) {
        if (!ok) throw new AssertionError(field);
    }

    static void studentReservesThenStandardIsFull() {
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

    static void courseWithoutSeatsIsFull() {
        Course course = new Course("Java Advanced", 10000, 0);
        ReservationService service = new ReservationService(course);
        check(service.reserve(new Student("Vullnet", "STUDENT")).equals("FULL"), "Pa vende: rezultati");
        check(course.seats == 0, "Pa vende: kapaciteti");
        check(service.charges.isEmpty(), "Pa vende: pagesat");
        check(service.rows.isEmpty(), "Pa vende: rezervimet");
        check(service.messages.isEmpty(), "Pa vende: njoftimet");
    }

    static void standardStudentReservesFirst() {
        Course course = new Course("Java Advanced", 10000, 1);
        ReservationService service = new ReservationService(course);
        check(service.reserve(new Student("Ben", "STANDARD")).equals("CONFIRMED"), "STANDARD: rezultati");
        check(course.seats == 0, "STANDARD: kapaciteti");
        check(service.charges.equals(List.of(10000)), "STANDARD: pagesat");
        Reservation r = service.rows.get(0);
        check(r.student.equals("Ben") && r.cents == 10000, "STANDARD: rezervimi");
        check(service.messages.equals(List.of("Ben, Java Advanced u konfirmua për 100,00 €")), "STANDARD: SMS");
    }

    public static void main(String[] args) {
        studentReservesThenStandardIsFull();
        courseWithoutSeatsIsFull();
        standardStudentReservesFirst();
        System.out.println("OK");
    }
}
