package DSA.question.array;

import java.util.Arrays;
import java.util.Comparator;

//Given an array, write a function to get first, second best
//scores from the array and return it in new array.
public class BestScoreInArray {
    public static int[] findTopTwoScores(int[] array) {
        int firstHighest = Integer.MIN_VALUE;
        int secondHighest = Integer.MIN_VALUE;

        for (int score : array) {
            if (score > firstHighest) {
                secondHighest = firstHighest;
                firstHighest = score;
            } else if (score > secondHighest && score < firstHighest) {
                secondHighest = score;
            }
        }

        return new int[]{firstHighest, secondHighest};
    }
    public static void main(String[] args) {
      int []  myArray = {84,85,86,87,85,90,85,83,23,45,84,1,2,0};
      System.out.println(Arrays.toString(findTopTwoScores(myArray) ));// {90, 87}

       Integer  i = Arrays.stream(myArray).boxed().sorted(Comparator.comparing(Integer::intValue).reversed()).skip(1).findFirst().get();

       System.out.println(i);
    }
}
