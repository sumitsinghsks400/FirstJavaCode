package InterviewQuestionAnswer1;

import java.util.Arrays;

public class traimPlatForm {


        public static void main(String[] args) {

            int[][] trainTimings = new int[][]{{600,700},{630,820},{1200,1500}};
            //expected answer is : 2

            int numPlatformsRequired = getNumPlatformsRequired(trainTimings);
            System.out.println("Number of platforms required at the train station is/are : " + numPlatformsRequired);
        }

        static int getNumPlatformsRequired(int[][] trainTimings){

            int size = trainTimings.length;
            int[] arrival = new int[size];
            int[] departure = new int[size];

            for(int i=0;i<size;i++) {

                arrival[i] = trainTimings[i][0];
                departure[i]= trainTimings[i][1];
            }
            Arrays.sort(arrival);
            Arrays.sort(departure);

            int platforms =0;
            int maxplatform =0;
            int i=0; int j=0;

            while(i<size) {
                if(arrival[i] < departure[j]) {
                    platforms++;

                    maxplatform= Math.max(maxplatform, platforms);
                    i++;

                }else {
                    platforms--;
                    j++;
                }
            }


            return maxplatform;
        }
    }

