public final class PercentageDiscount implements PricingRule {
    private final int percent;

    public PercentageDiscount(int percent) {
        if (percent < 0 || percent > 100) throw new IllegalArgumentException("percent");
        this.percent = percent;
    }

    @Override
    public int apply(int fee) {
        return (int) (fee * (100L - percent) / 100);
    }
}
