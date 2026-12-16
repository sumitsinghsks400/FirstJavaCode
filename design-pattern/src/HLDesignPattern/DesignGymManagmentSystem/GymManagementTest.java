package HLDesignPattern.DesignGymManagmentSystem;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.Assert.assertThrows;
import static org.junit.jupiter.api.Assertions.*;
import static org.testng.AssertJUnit.assertEquals;

class GymManagementTest {

    private GymManagement gym;

    @BeforeEach
    void setup() {
        gym = new GymManagement();
    }

    @Test
    void shouldAddMember() {

        MembershipPlan plan =
                new MembershipPlan("Gold",2500);

        Member member =
                new Member(1,"Sumit",plan);

        gym.addMember(member);

        assertEquals("Sumit",
                gym.getMember(1).getName());
    }

    @Test
    void shouldAddTrainer() {

        Trainer trainer =
                new Trainer(101,"Rahul");

        gym.addTrainer(trainer);

        assertEquals("Rahul",
                gym.getTrainer(101).getName());
    }

    @Test
    void shouldAssignTrainer() {

        MembershipPlan plan =
                new MembershipPlan("Gold",2500);

        Member member =
                new Member(1,"Sumit",plan);

        Trainer trainer =
                new Trainer(101,"Rahul");

        gym.addMember(member);
        gym.addTrainer(trainer);

        gym.assignTrainer(1,101);

        assertEquals("Rahul",
                gym.getMember(1)
                        .getTrainer()
                        .getName());
    }

    @Test
    void shouldCheckInMember() {

        MembershipPlan plan =
                new MembershipPlan("Silver",1500);

        Member member =
                new Member(2,"Amit",plan);

        gym.addMember(member);

        gym.checkIn(2);

        assertTrue(gym.getMember(2).isCheckedIn());
    }

    @Test
    void shouldReturnAllMembers() {

        MembershipPlan plan =
                new MembershipPlan("Gold",2500);

        gym.addMember(new Member(1,"Sumit",plan));
        gym.addMember(new Member(2,"Amit",plan));

        assertEquals(2,
                gym.getAllMembers().size());
    }

    @Test
    void shouldThrowWhenMemberNotFound() {

        Exception ex = assertThrows(
                IllegalArgumentException.class,
                () -> gym.checkIn(99));

        assertEquals("Member not found",
                ex.getMessage());
    }
}