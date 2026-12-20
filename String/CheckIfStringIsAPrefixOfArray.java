import java.util.*;
public class CheckIfStringIsAPrefixOfArray {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < words.length; i++) {
            sb.append(words[i]);
            if (sb.length() == s.length()) {
                return s.equals(sb.toString());
            }
            if (sb.length() > s.length()) {
                return false;
            }
        }
        return false;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        int n = sc.nextInt();
        String[] words = new String[n];
        for (int i = 0; i < n; i++) {
            words[i] = sc.next();
        }
        CheckIfStringIsAPrefixOfArray obj = new CheckIfStringIsAPrefixOfArray();
        System.out.println(obj.isPrefixString(s, words));
        sc.close();
    }
}
