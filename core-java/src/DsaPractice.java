import java.util.Scanner;

public class DsaPractice {
    public static void main(){
        /*
TASK 1: Rainfall Tracking:

Write a program to track rainfall data for 3 cities over 4
months. Using a 2D array, we can store the data, calculate the
average rainfall for each city, and display the rainfall data in a
tabular format.
         */

        //rainfall tracking
        Scanner scanner = new Scanner(System.in);


        double[][] rainData = new double[3][4];

        //take input
        for(int i=0;i<3;i++){
            for(int j=0;j<4;j++){
                System.out.print("Enter value for city "+(i+1)+" and month "+(j+1)+": ");
                rainData[i][j] = scanner.nextDouble();
            }
        }

        System.out.println("\nCities    Month 1    Month 2    Month 3    Month 4");
        for(double[] num : rainData){
            System.out.print("          ");
            for(double val : num){
                System.out.print(val+"        ");
            }
            System.out.println();
        }

        //
        scanner.close();
    }
}
