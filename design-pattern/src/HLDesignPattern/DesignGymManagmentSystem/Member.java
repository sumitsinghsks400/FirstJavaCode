package HLDesignPattern.DesignGymManagmentSystem;

public class Member {

    private int id;
    private String name;
    private MembershipPlan plan;
    private Trainer trainer;
    private boolean checkedIn;

    public Member(int id, String name, MembershipPlan plan) {
        this.id = id;
        this.name = name;
        this.plan = plan;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public MembershipPlan getPlan() {
        return plan;
    }

    public Trainer getTrainer() {
        return trainer;
    }

    public void assignTrainer(Trainer trainer) {
        this.trainer = trainer;
    }

    public boolean isCheckedIn() {
        return checkedIn;
    }

    public void checkIn() {
        checkedIn = true;
    }
}