package CollectsDemo.Map;

import java.util.Comparator;
import java.util.LinkedHashMap;

public class MapLinkedHahMap {
    public static void main(String[] args) {
        LinkedHashMap<Integer,String> linkedHashMap= new LinkedHashMap<>(16,.75f,true);

        linkedHashMap.put(1,"a");
        linkedHashMap.put(2,"b");
        linkedHashMap.get(1);

        System.out.println(linkedHashMap.entrySet());



        Comparator<String> c= (a,b)->a.length()> b.length()?1:-1;

        Comparator<String> c1 = (a, b) -> Integer.compare(a.length(), b.length());
        System.out.println(c1);

        Comparator<String> c2 =
                (a, b) -> Integer.compare(a.length(), b.length());

    }
}
