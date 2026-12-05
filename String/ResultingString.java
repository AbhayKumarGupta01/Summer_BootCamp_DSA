import java.util.*;
public class ResultingString {
    public static String resultingString(String s) {
        Stack<Character> stk = new Stack<>();
        for (int i = 0; i < s.length(); i++) {
            char curr = s.charAt(i);
            if (stk.isEmpty()) {
                stk.push(curr);
            } else {
                char prev = stk.peek();
                int diff = Math.abs(curr - prev);
                if (diff == 1 || diff == 25) {
                    stk.pop();
                } else {
                    stk.push(curr);
                }
            }
        }
        StringBuilder sb = new StringBuilder();
        while (!stk.isEmpty()) {
            sb.append(stk.pop());
        }
        return sb.reverse().toString();
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.nextLine();
        System.out.println(resultingString(s));
        sc.close();
    }
}
