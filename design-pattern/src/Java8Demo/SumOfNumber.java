package Java8Demo;

import java.util.Arrays;

public class SumOfNumber {
    public static void main(String[] args) {
        //int arr [] = {1,2,3,4,5,6};
        Arrays.asList(7,2,3,4,5,6).stream().mapToInt(a->a).reduce(Integer::sum).stream().forEach(System.out::println);
    }
}
