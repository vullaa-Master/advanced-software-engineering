import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ReservationService {
    private final Course course;
    private final PricingService pricing;
    public final List<Reservation> rows = new ArrayList<>();
    public final List<Integer> charges = new ArrayList<>();
    public final List<String> messages = new ArrayList<>();

    public ReservationService(Course course) {
        this(course, new PricingService());
    }

    public ReservationService(Course course, PricingService pricing) {
        this.course = course;
        this.pricing = pricing;
    }

    public String reserve(Student s) {
        if (course.seats <= 0) return "FULL";
        int total = pricing.price(s.plan, course.fee);
        charges.add(total);
        course.seats--;
        rows.add(new Reservation(s.name, course.title, total));
        String price = String.format(Locale.ROOT, "%d,%02d €", total / 100, total % 100);
        messages.add(s.name + ", " + course.title + " u konfirmua për " + price);
        return "CONFIRMED";
    }
}
