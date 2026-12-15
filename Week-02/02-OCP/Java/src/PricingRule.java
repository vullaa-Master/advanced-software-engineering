@FunctionalInterface
public interface PricingRule {
    int apply(int fee);
}
