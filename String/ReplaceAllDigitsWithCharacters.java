import java.util.*;
public class ReplaceAllDigitsWithCharacters {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < s.length(); i++) {
            char ch = s.charAt(i);
            if (Character.isLetter(ch)) {
                sb.append(ch);
            } else {
                int num = s.charAt(i) - '0';
                char next = s.charAt(i - 1);
                next += num;
                sb.append(next);
            }
        }
        return sb.toString();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        ReplaceAllDigitsWithCharacters obj = new ReplaceAllDigitsWithCharacters();
        System.out.println(obj.replaceDigits(s));
        sc.close();
    }
}
