import java.util.Scanner;

public class ArraySortDemo {
    public static void main(String[] args) {
        var sc= new Scanner(System.in);
        System.out.println("Enter the size of array");
        int size = sc.nextInt();
        int arr[]= new int[size];
        System.out.println("Enter the elements of the array");
         for (int i = 0; i < arr.length; i++) {
            arr[i]= sc.nextInt();
         }

        Arrays.sort(arr);
        System.out.println("Sorted Array:");
        for(int i: arr){
            System.out.print(i +" ");
        }
        sc.close();
    
        }
    }

