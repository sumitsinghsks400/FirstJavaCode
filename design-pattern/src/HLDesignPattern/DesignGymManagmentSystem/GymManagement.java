package HLDesignPattern.DesignGymManagmentSystem;

import java.util.*;

public class GymManagement {

    private Map<Integer, Member> members = new HashMap<>();
    private Map<Integer, Trainer> trainers = new HashMap<>();

    public void addMember(Member member) {
        members.put(member.getId(), member);
    }

    public void addTrainer(Trainer trainer) {
        trainers.put(trainer.getId(), trainer);
    }

    public Member getMember(int id) {
        return members.get(id);
    }

    public Trainer getTrainer(int id) {
        return trainers.get(id);
    }

    public void assignTrainer(int memberId, int trainerId) {

        Member member = members.get(memberId);
        Trainer trainer = trainers.get(trainerId);

        if (member == null)
            throw new IllegalArgumentException("Member not found");

        if (trainer == null)
            throw new IllegalArgumentException("Trainer not found");

        member.assignTrainer(trainer);
    }

    public void checkIn(int memberId) {

        Member member = members.get(memberId);

        if (member == null)
            throw new IllegalArgumentException("Member not found");

        member.checkIn();
    }

    public List<Member> getAllMembers() {
        return new ArrayList<>(members.values());
    }
}