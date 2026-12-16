package HLDesignPattern.DesignGymManagmentSystem;

public class Main {

    public static void main(String[] args) {

        GymManagement gym = new GymManagement();

        MembershipPlan plan =
                new MembershipPlan("Gold",2500);

        Trainer trainer =
                new Trainer(101,"Rahul");

        Member member =
                new Member(1,"Sumit",plan);

        gym.addTrainer(trainer);
        gym.addMember(member);

        gym.assignTrainer(1,101);
        gym.checkIn(1);

        System.out.println(member.getName());
        System.out.println(member.getTrainer().getName());
        System.out.println(member.isCheckedIn());
    }
}