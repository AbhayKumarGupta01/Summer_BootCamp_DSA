
import java.util.Scanner;

public class FindTheDifference {

    public char findTheDifference(String s, String t) {
        char ans = 0;

        for (char ch : s.toCharArray()) {
            ans ^= ch;
        }

        for (char ch : t.toCharArray()) {
            ans ^= ch;
        }

        return ans;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s = sc.nextLine();
        String t = sc.nextLine();

        FindTheDifference obj = new FindTheDifference();

        System.out.println(obj.findTheDifference(s, t));

        sc.close();
    }
}
