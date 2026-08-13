public enum MembershipType {
    REGULAR(0.0),
    STUDENT(0.2),
    VIP(0.5);

    private final double waiverRate;

    MembershipType(double waiverRate) {
        this.waiverRate = waiverRate;
    }

    public double getWaiverRate() {
        return waiverRate;
    }
}
