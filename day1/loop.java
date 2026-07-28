import java.util.Scanner;

public class loop{
    public static void main(String [] args){
        var sc = new Scanner(System.in);
        System.out.println("Enter No of terms to print:");
        var noOfTerms = sc.nextInt();
        int fib1 = 0, fib2 = 1;
        int currentTerm = 1;
        while (currentTerm <= noOfTerms){
            System.out.print(fib1 + " ");
            int temp = fib1 + fib2;
            fib1 = fib2;
            fib2 = temp;
            ++currentTerm;
        }
    }
}