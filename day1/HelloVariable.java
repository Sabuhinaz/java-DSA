import java.util.Scanner;
public class HelloVariable {
    public static void main(String[] args){
        System.out.print("Hello Variable demo");
        System.out.println("Hello line");
        Scanner sc=new Scanner(System.in);

        String name=sc.nextLine();
        System.out.println(name);
    }
}