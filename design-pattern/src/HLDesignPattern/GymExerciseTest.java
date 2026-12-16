package HLDesignPattern;


import org.junit.Test;

import static org.testng.AssertJUnit.assertEquals;

public class GymExerciseTest {

    @Test
    public void testExample() {

        int[] arr = {30, 32, 35, 33, 40, 41};

        assertEquals(4,
                GymExercise.longestBalancedWorkout(arr, 5));
    }

    @Test
    public void testAllSame() {

        int[] arr = {20,20,20,20};

        assertEquals(4,
                GymExercise.longestBalancedWorkout(arr,0));
    }

    @Test
    public void testSingleElement() {

        int[] arr = {15};

        assertEquals(1,
                GymExercise.longestBalancedWorkout(arr,3));
    }

    @Test
    public void testIncreasing() {

        int[] arr = {10,11,12,13,14};

        assertEquals(3,
                GymExercise.longestBalancedWorkout(arr,2));
    }

    @Test
    public void testNoWindow() {

        int[] arr = {5,15,25};

        assertEquals(1,
                GymExercise.longestBalancedWorkout(arr,0));
    }

    @Test
    public void testLargeWindow() {

        int[] arr = {10,20,30,40};

        assertEquals(4,
                GymExercise.longestBalancedWorkout(arr,30));
    }

    @Test
    public void testMixedValues() {

        int[] arr = {4,2,2,2,4,4,2,2};

        assertEquals(8,
                GymExercise.longestBalancedWorkout(arr,2));
    }
}