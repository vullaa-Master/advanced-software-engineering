import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

class ConfirmationNotifier {
    final List<String> messages = new ArrayList<>();

    void send(Reservation r) {
        messages.add(r.student + ", " + r.course + " u konfirmua për " + euros(r.cents));
    }

    static String euros(int cents) {
        return String.format(Locale.ROOT, "%d,%02d €", cents / 100, cents % 100);
    }
}
