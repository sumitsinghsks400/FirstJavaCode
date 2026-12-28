package Java8Demo;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.stream.Collectors;

public class NonRepeatedCharaclter {
    public static void main(String[] args) {
        String s = "asumitkumar";
        Arrays.stream(s.split(""));
       Character c= s.chars().mapToObj(a->(char)a).collect(Collectors.groupingBy(k->k, LinkedHashMap::new,Collectors.counting())).entrySet()
                .stream().filter(v->v.getValue() ==1).findFirst().get().getKey();
       System.out.println(c);
       LinkedHashMap<Character,Integer> map = new LinkedHashMap<>();
       for(int i=0; i<s.length();i++) {
           char chars = s.charAt(i);

           map.merge(chars,1, Integer::sum);
         //  map.put(chars, map.containsKey(chars) ? map.get(chars)+1:1);

       }
     Character CC=  map.entrySet().stream().filter(aa->aa.getValue() >1).findFirst().get().getKey();
       System.out.println(CC);

        Character  cs = s.chars().mapToObj(a->(char)a).collect(Collectors.groupingBy(d->d,Collectors.counting())).entrySet()
           .stream().filter(g->g.getValue() ==1).findFirst().get().getKey();

        System.out.println(cs);
    }
}
