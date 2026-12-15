final class PricingPlans {
    private PricingPlans() {
    }

    static void registerDefaults(PricingService pricing) {
        pricing.register("STANDARD", new PercentageDiscount(0))
               .register("STUDENT", new PercentageDiscount(10))
               .register("PROFESSOR", new PercentageDiscount(20))
               .register("ALUMNI", new PercentageDiscount(15))
               .register("STAFF", new PercentageDiscount(25));
    }
}
