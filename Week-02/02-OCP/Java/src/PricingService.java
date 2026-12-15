import java.util.HashMap;
import java.util.Map;

public class PricingService {
    private static final PricingRule NO_DISCOUNT = fee -> fee;
    private final Map<String, PricingRule> rules = new HashMap<>();

    public PricingService() {
        PricingPlans.registerDefaults(this);
    }

    public static PricingService empty() {
        return new PricingService(true);
    }

    private PricingService(boolean empty) {
    }

    public PricingService register(String plan, PricingRule rule) {
        rules.put(plan, rule);
        return this;
    }

    public int price(String plan, int fee) {
        return rules.getOrDefault(plan, NO_DISCOUNT).apply(fee);
    }
}
