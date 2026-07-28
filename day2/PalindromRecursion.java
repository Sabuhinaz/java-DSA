import java.util.Scanner;

class PalindromRecursion {
    static int rev = 0;

    static int reverse(int n) {
        if (n == 0)
            return rev;

        rev = rev * 10 + n % 10;
        return reverse(n / 10);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int temp = n;

        int r = reverse(n);

        System.out.println("Reversed Number = " + r);

        if (temp == r)
            System.out.println("Palindrome");
        else
            System.out.println("Not Palindrome");

        sc.close();
    }
}

     