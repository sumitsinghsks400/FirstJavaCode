package DSA.Array;

public class InserationOfArray {
    int arr[]= null;
    public InserationOfArray(int arrayOfSize) {
        arr= new int[arrayOfSize];
        for(int i=0; i<arr.length; i++ ) {
            arr[i]= Integer.MIN_VALUE;

        }


    }
    public  void insert(int location, int valueToBeInsert) {
       try {
           if (arr[location] == Integer.MIN_VALUE) {
               arr[location] = valueToBeInsert;
               System.out.println("successfully Insert");
           } else {
               System.out.println("cell is  alreaday occupied");
           }
       }catch (ArrayIndexOutOfBoundsException e) {
           System.out.println("Invalid index  to access array");
       }
    }

    //    //TravversArray Array

    public  void traverseArray() {
        for(int i=0; i<arr.length;i++) {
            System.out.print(arr[i] + " ");
        }


    }

    //Search in arr

    public  void  searchArray(int a) {
        for(int i=0; i<arr.length;i++) {
            if (arr[i]==a) {
                System.out.print(arr[i] + " ");
                return;// to stop the for loop
            } else {
                System.out.println("arr element not found");
            }

        }
    }
    //Delet value of array

    public  void deleteArray(int valueDelatedIndex) {
        try{
         arr[valueDelatedIndex] = Integer.MIN_VALUE;
         System.out.println("successFully deleted");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println(" array index out of bound not deleted");
        }

    }

    public static void main(String[] args) {
        InserationOfArray  in = new InserationOfArray(10);

        in.insert(0,23);
        in.insert(1,23);
        in.insert(7,98);
        in.insert(7,98);
       in.insert(34, 767);

       System.out.println(in.arr[2]);

       // in.traverseArray();
        in.searchArray(23);
        in.deleteArray(0);





    }
}
