package HLDesignPattern.DesignGymManagmentSystem;

public class MembershipPlan {

    private String planName;
    private double monthlyFee;

    public MembershipPlan(String planName, double monthlyFee) {
        this.planName = planName;
        this.monthlyFee = monthlyFee;
    }

    public String getPlanName() {
        return planName;
    }

    public double getMonthlyFee() {
        return monthlyFee;
    }
}