public abstract class MembershipPlan implements Billable {
    private String planCode;
    private String clientName;
    private int months;
    private double baseMonthlyFee;
    private boolean autoRenew;

    public MembershipPlan(String planCode, String clientName, int months, double baseMonthlyFee, boolean autoRenew) {
        this.planCode = planCode;
        this.clientName = clientName;
        this.months = months;
        this.baseMonthlyFee = baseMonthlyFee;
        this.autoRenew = autoRenew;
    }

    public String getPlanCode() {return planCode;}
    public String getClientName() {return clientName;}
    public int getMonths() {return months;}
    public double getBaseMonthlyFee() {return baseMonthlyFee;}
    public boolean isAutoRenew() {return autoRenew;}

    public abstract String getPlanType();
    public abstract double calculateMonthlyNetPrice();

    public double calculateMonthlyGrossPrice(){
        return this.baseMonthlyFee;
    }

    public double calculateTotalNetPrice(){
        double sum = calculateMonthlyNetPrice();
        sum = sum * this.months;
        return sum;
    }

    public final void printSummary(){
        System.out.println(this.getPlanType());
        System.out.println(this.calculateMonthlyNetPrice());
        System.out.println(this.calculateMonthlyGrossPrice());
        System.out.println(this.calculateTotalNetPrice());
    }

    @Override
    public String toString() {
        return "MembershipPlan: {" +
                "planCode='" + planCode + '\'' +
                ", clientName='" + clientName + '\'' +
                ", months=" + months +
                ", baseMonthlyFee=" + baseMonthlyFee +
                ", autoRenew=" + autoRenew +
                '}';
    }
}
