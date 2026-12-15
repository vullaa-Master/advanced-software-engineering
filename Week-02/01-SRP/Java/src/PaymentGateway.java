import java.util.ArrayList;
import java.util.List;

class PaymentGateway {
    final List<Integer> charges = new ArrayList<>();

    void charge(int cents) {
        charges.add(cents);
    }
}
