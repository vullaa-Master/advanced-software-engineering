import java.util.Map;
import java.util.HashMap;

@FunctionalInterface
interface Policy {
    int price(int fee);
}

class Pricing {
    private final Map<String, Policy> plans = new HashMap<>();

    void register(String plan, Policy rule) {
        plans.put(plan, rule);
    }

    int price(String plan, int fee) {
        Policy rule = plans.getOrDefault(plan, c -> c);
        return rule.price(fee);
    }
}

public class PricingInterface {
    static Pricing configure() {
        Pricing p = new Pricing();

        p.register("STUDENT", c -> (int)(c * 90L / 100));
        p.register("PROFESSOR", c -> (int)(c * 80L / 100));
        p.register("ALUMNI", c -> (int)(c * 85L / 100));

        return p;
    }

    public static void main(String[] args) {
        Pricing p = configure();

        System.out.println(p.price("STUDENT", 10000));
        System.out.println(p.price("PROFESSOR", 10000));
        System.out.println(p.price("ALUMNI", 10000));
        System.out.println(p.price("STANDARD", 10000));
    }
}