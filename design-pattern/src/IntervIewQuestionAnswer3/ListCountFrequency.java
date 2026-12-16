package IntervIewQuestionAnswer3;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.stream.Collectors;

public class ListCountFrequency {
    public static void main(String[] args) {
        List<String> list = Arrays.asList(
                " Sumit",
                "amit",
                " Bob ",
                null,
                " Sachin",
                "Bob",
                " Suresh ",
                " "
        );

        Map<String, Long> result = list.stream()
                .filter(Objects::nonNull)
                .map(String::trim)              // Remove leading/trailing spaces
                .filter(s -> !s.isEmpty())      // Remove empty strings
                .filter(s -> Character.isUpperCase(s.charAt(0)))
                .collect(Collectors.groupingBy(
                        s -> s,
                        Collectors.counting()
                ));

        System.out.println(result);
    }
}
