public class GymMembershipPlan extends MembershipPlan implements Freezable {
    private int entriesPerMonth;
    private boolean saunaAccess;

    public GymMembershipPlan(String planCode, String clientName, int months, double baseMonthlyFee, boolean autoRenew, int entriesPerMonth, boolean saunaAccess) {
        super(planCode, clientName, months, baseMonthlyFee, autoRenew);
        this.entriesPerMonth = entriesPerMonth;
        this.saunaAccess = saunaAccess;
    }

    @Override
    public String getPlanType() {
        return "Gym Membership Plan";
    }

    @Override
    public double calculateMonthlyNetPrice() {
        double sum = this.getBaseMonthlyFee();
        sum = sum + (this.entriesPerMonth*4);
        if (this.saunaAccess){sum += 25;}
        if (this.isAutoRenew()){sum -= 10;}
        return sum;
    }

    @Override
    public boolean canFreeze() {
        return this.getMonths() >= 3;
    }

    @Override
    public String toString() {
        return "GymMembershipPlan: {" +
                "entriesPerMonth=" + entriesPerMonth +
                ", saunaAccess=" + saunaAccess +
                '}';
    }
}
