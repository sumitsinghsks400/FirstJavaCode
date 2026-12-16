package HLDesignPattern;

import java.util.*;

public class GymExercise {

    public static int longestBalancedWorkout(int[] durations, int k) {

        Deque<Integer> maxDeque = new LinkedList<>();
        Deque<Integer> minDeque = new LinkedList<>();

        int left = 0;
        int answer = 0;

        for (int right = 0; right < durations.length; right++) {

            while (!maxDeque.isEmpty()
                    && durations[maxDeque.peekLast()] <= durations[right]) {
                maxDeque.pollLast();
            }
            maxDeque.offerLast(right);

            while (!minDeque.isEmpty()
                    && durations[minDeque.peekLast()] >= durations[right]) {
                minDeque.pollLast();
            }
            minDeque.offerLast(right);

            while (durations[maxDeque.peekFirst()]
                    - durations[minDeque.peekFirst()] > k) {

                if (maxDeque.peekFirst() == left)
                    maxDeque.pollFirst();

                if (minDeque.peekFirst() == left)
                    minDeque.pollFirst();

                left++;
            }

            answer = Math.max(answer, right - left + 1);
        }

        return answer;
    }
}
