import java.util.Scanner;

public class DsaPractice {
    public static void main(){

        //bubble sort
        Scanner scanner = new Scanner(System.in);
        int[] arr = {6,4,3,2,1,5,7,10,8,9};

        for (int j : arr) {
            System.out.print(j + " ");
        }
        System.out.println();

//        for(int i=0;i<arr.length;i++){
//            for(int j=0;j<arr.length-i-1;j++){
//                if(arr[j+1]<arr[j]){
//                    int temp=arr[j];
//                    arr[j]=arr[j+1];
//                    arr[j+1]=temp;
//                }
//            }
//        }
//        System.out.println();
//        for (int j : arr) {
//            System.out.print(j + " ");
//        }
        //insertion sort
        for(int i=1;i<arr.length;i++){
            int j=i-1;
            int curr=arr[i];
            while(j>=0&&curr<arr[j]){
                arr[j+1]=arr[j];
                j--;
            }

            arr[j+1]=curr;
        }
        for (int j : arr) {
            System.out.print(j + " ");
        }

        scanner.close();
    }
}
