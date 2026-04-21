public class OnlineCoachingPlan extends MembershipPlan implements RemoteAccess {
    private int videoConsultations;
    private boolean mealPlanIncluded;
    private boolean recordedLibraryAccess;

    public OnlineCoachingPlan(String planCode, String clientName, int months, double baseMonthlyFee, boolean autoRenew, int videoConsultations, boolean mealPlanIncluded, boolean recordedLibraryAccess) {
        super(planCode, clientName, months, baseMonthlyFee, autoRenew);
        this.videoConsultations = videoConsultations;
        this.mealPlanIncluded = mealPlanIncluded;
        this.recordedLibraryAccess = recordedLibraryAccess;
    }

    @Override
    public String getPlanType() {
        return "Online Coaching Plan";
    }

    @Override
    public double calculateMonthlyNetPrice() {
        double sum = this.getBaseMonthlyFee();
        sum = sum + (this.videoConsultations * 45);
        if (this.mealPlanIncluded) {sum += 60;}
        if (this.recordedLibraryAccess) {sum += 20;}
        if (this.isAutoRenew()) {sum -= 12;}
        return sum;
    }

    @Override
    public boolean hasOnlineAccess() {
        return true;
    }

    @Override
    public String toString() {
        return "OnlineCoachingPlan: {" +
                "videoConsultations=" + videoConsultations +
                ", mealPlanIncluded=" + mealPlanIncluded +
                ", recordedLibraryAccess=" + recordedLibraryAccess +
                '}';
    }
}
