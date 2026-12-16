package DSA.arrayList;

import java.util.ArrayList;

public class InsertArrayList {
    public static void main(String[] args) {
        ArrayList<Integer> arrayList = new ArrayList<>();
        arrayList.add(10);
        arrayList.add(30);
        arrayList.add(40);
     java.util.Iterator<Integer> list = arrayList.iterator();
     while (list.hasNext()) {
         System.out.println(list.next());
     }
    }
}
