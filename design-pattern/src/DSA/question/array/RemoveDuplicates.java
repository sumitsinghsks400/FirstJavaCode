package DSA.question.array;

import java.util.Arrays;

public class RemoveDuplicates {
    public static int[] removeDuplicate(int[] arr) {
        //   TODO
      return  Arrays.stream(arr).distinct().toArray();
    }
    public static void main(String[] args) {
        int[] r ={1, 1, 2, 2, 3, 4, 5};

        int n = r.length;
        int[] unique= new int[n];
        int index =0;
        for(int i=0;i<n;i++) {
            boolean deplicate= false;
            for(int j=i+1; j< n;j++) {

                if(r[i]==r[j]) {
                    deplicate=true;
                    break;
                }
            }
            if(!deplicate) {
                unique[index++] = r[i];
            }

        }
        int[] result = Arrays.copyOf(unique, index); // trim trailing zeros
        System.out.println(Arrays.toString(result)); // [1, 2, 3, 4, 5]


        System.out.println( Arrays.toString(removeDuplicate(r)));
    }
}
