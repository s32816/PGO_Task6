public class PersonalTrainingPlan extends MembershipPlan {
    private int sessionsPerMonth;
    private int trainerLevel;
    private boolean dietConsultationIncluded;

    public PersonalTrainingPlan(String planCode, String clientName, int months, double baseMonthlyFee, boolean autoRenew, int sessionsPerMonth, int trainerLevel, boolean dietConsultationIncluded) {
        super(planCode, clientName, months, baseMonthlyFee, autoRenew);
        this.sessionsPerMonth = sessionsPerMonth;
        this.trainerLevel = trainerLevel;
        this.dietConsultationIncluded = dietConsultationIncluded;
    }

    @Override
    public String getPlanType() {
        return "Personal Training Plan";
    }

    @Override
    public double calculateMonthlyNetPrice() {
        double sum = this.getBaseMonthlyFee();
        sum = sum + (this.sessionsPerMonth * 70);
        if (this.trainerLevel == 2) {sum += 90;} else if (this.trainerLevel == 3) {sum += 180;}
        if (this.dietConsultationIncluded) {sum += 50;}
        if (this.isAutoRenew()) {sum -= 15;}
        return sum;
    }

    @Override
    public String toString() {
        return "PersonalTrainingPlan: {" +
                "sessionsPerMonth=" + sessionsPerMonth +
                ", trainerLevel=" + trainerLevel +
                ", dietConsultationIncluded=" + dietConsultationIncluded +
                '}';
    }
}
