package DSA.question.array;

import java.util.Arrays;
//Given a sorted array nums, remove the duplicates in-place
//such that each element appears only once and returns the new length.
//Do not allocate extra space for another array; you must do this by
//modifying the input array in-place with O(1) extra memory.
public class RemoveDuplicatesElement {
    public static void main(String[] args) {
      int[]  nums = {1, 1, 2,4,8,8,8,5,6};
         if (nums.length==0){
             return ;
         }
       int i=0;
         for(int j=1;j<nums.length;j++){
          if(nums[j] !=nums[i]) {
              i++;
              nums[i] = nums[j];
          }

         }
        int count = i + 1; // 2
        System.out.println("Unique count: " + count);
        System.out.println(Arrays.toString(Arrays.copyOf(nums, count))); // [1, 2]

    }
}
