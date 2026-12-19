import java.util.Scanner;
public class InterleavingString {
    static byte[][] memo;
    public static boolean isInterleave(String s1, String s2, String s3) {
        int m = s1.length();
        int n = s2.length();
        if(m + n != s3.length()) {
            return false;
        }
        memo = new byte[m + 1][n + 1];
        return solve(s1, s2, s3, 0, 0);
    }
    public static boolean solve(String s1, String s2, String s3, int i, int j) {
        if(i == s1.length() && j == s2.length()) {
            return true;
        }
        if(memo[i][j] != 0) {
            return memo[i][j] == 1;
        }
        int k = i + j;
        boolean first = false;
        boolean second = false;
        if(i < s1.length() && s1.charAt(i) == s3.charAt(k)) {
            first = solve(s1, s2, s3, i + 1, j);
        }
        if(j < s2.length() && s2.charAt(j) == s3.charAt(k)) {
            second = solve(s1, s2, s3, i, j + 1);
        }
        memo[i][j] = (byte)(first || second ? 1 : -1);
        return first || second;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String s1 = sc.nextLine();
        String s2 = sc.nextLine();
        String s3 = sc.nextLine();

        System.out.println(isInterleave(s1, s2, s3));

        sc.close();
    }
}