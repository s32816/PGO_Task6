public class CorporateWellnessPlan extends MembershipPlan implements RemoteAccess, Freezable {
    private int employeeCount;
    private int workshopsPerMonth;
    private boolean onlineDashboard;

    public CorporateWellnessPlan(String planCode, String clientName, int months, double baseMonthlyFee, boolean autoRenew, int employeeCount, int workshopsPerMonth, boolean onlineDashboard) {
        super(planCode, clientName, months, baseMonthlyFee, autoRenew);
        this.employeeCount = employeeCount;
        this.workshopsPerMonth = workshopsPerMonth;
        this.onlineDashboard = onlineDashboard;
    }

    @Override
    public String getPlanType() {
        return "Corporate Wellness Plan";
    }

    @Override
    public double calculateMonthlyNetPrice() {
        double sum = this.getBaseMonthlyFee();
        sum = sum + (this.employeeCount * 18);
        sum = sum + (this.workshopsPerMonth * 220);
        if (this.employeeCount >= 20) {sum = sum - (sum * 0.12);}
        if (this.onlineDashboard) {sum += 80;}
        return sum;
    }

    @Override
    public boolean canFreeze() {
        return this.getMonths() >= 6 && this.workshopsPerMonth == 0;
    }

    @Override
    public boolean hasOnlineAccess() {
        return this.onlineDashboard;
    }

    @Override
    public String toString() {
        return "CorporateWellnessPlan: {" +
                "employeeCount=" + employeeCount +
                ", workshopsPerMonth=" + workshopsPerMonth +
                ", onlineDashboard=" + onlineDashboard +
                '}';
    }
}
