package DSA.Array.InterviewQuestion;


import java.util.Scanner;

public class CalculateAverageTemp {
    public static void main(String[] args) {
//        Scanner sc = new Scanner(System.in);
//        System.out.println("How many days High temperatures");
//
//        int  numberOfDays = sc.nextInt();
//        int sum=0;
//        for(int i=1;i<=numberOfDays; i++) {
//            System.out.print("Days " + " " + i + "high Temp :-");
//            int temp = sc.nextInt();
//             sum +=temp;
//        }
//
//        double average = sum/numberOfDays ;
//        System.out.println();
//
//        System.out.println("Average temp :-" + average);

        Scanner sc = new Scanner(System.in);
        System.out.println("How many days High temperatures");

        int  numberOfDays = sc.nextInt();
        int [] temps = new int[numberOfDays];
        int sum=0;
        for(int i=0;i<temps.length; i++) {
            System.out.print("Days " + " " + i + "high Temp :-");
             temps[i] = sc.nextInt();
            sum +=temps[i];
        }

        double average = sum/numberOfDays ;
        System.out.println();
        // count number of days high temp

        int above=0;
        for(int i=0; i<temps.length; i++) {
            if(temps[i]>average) {
                above++;
            }
        }

        System.out.println("Average temp :-" + average);
        System.out.println(above + " number of days ");

    }
}
