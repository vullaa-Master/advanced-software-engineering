import java.util.ArrayList;
import java.util.List;

class MemoryStore {
    final List<Reservation> rows = new ArrayList<>();

    void save(Reservation r) {
        rows.add(r);
    }
}
