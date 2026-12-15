class Pricing {
    int price(String plan, int fee) {
        if (plan.equals("STUDENT")) return (int) (fee * 90L / 100);
        return fee;
    }
}
