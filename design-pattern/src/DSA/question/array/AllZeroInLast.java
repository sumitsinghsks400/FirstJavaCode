package DSA.question.array;

import java.util.Arrays;

public class AllZeroInLast {
    public static void main(String[] args) {
        int[] arr= {1,0,3,6,7,8,0};

        int index =0;
        for(int r : arr){
           if(r !=0){
               arr[index++] =r;
           }

        }
        while(index <arr.length) {
            arr[index++] =0;
        }

        System.out.println(Arrays.toString(arr));
    }
}
