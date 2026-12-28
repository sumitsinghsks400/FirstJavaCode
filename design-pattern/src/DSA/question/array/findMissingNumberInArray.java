package DSA.question.array;

public class findMissingNumberInArray {
    public static int  missingNumber(int[] arr) {
        int n = arr.length +1;

        int expected = n *(n+1)/2;
        int actual=0;

        for(int a : arr){
            actual +=a;
        }

        return  expected -actual;
    }
    public static void main(String[] args) {

       int[] myArray = {1,2,3,4,6};

       System.out.println(findMissingNumberInArray.missingNumber(myArray));

    }
}
