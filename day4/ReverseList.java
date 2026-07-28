import java.util.*;

public class Main {

    public static void reverseList(List<String> list) {
        int left = 0;
        int right = list.size() - 1;

        while (left < right) {
            String temp = list.get(left);
            list.set(left, list.get(right));
            list.set(right, temp);

            left++;
            right--;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        List<String> list = new ArrayList<>();

        System.out.print("Enter number of elements: ");
        int n = sc.nextInt();
        sc.nextLine(); // Consume newline

        System.out.println("Enter the elements:");
        for (int i = 0; i < n; i++) {
            list.add(sc.nextLine());
        }

        reverseList(list);

        System.out.println("Reversed List: " + list);

        sc.close();
    }
}
