import java.util.*;
public class KthDistinctStringInAnArray {
    public static String kthDistinct(String[] arr, int k) {
        HashMap<String, Integer> map = new HashMap<>();
        for (String s : arr) {
            map.put(s, map.getOrDefault(s, 0) + 1);
        }
        int count = 0;
        for (String s : arr) {
            if (map.get(s) == 1) {
                count++;

                if (count == k) {
                    return s;
                }
            }
        }
        return "";
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        String[] arr = new String[n];
        for (int i = 0; i < n; i++) {
            arr[i] = sc.next();
        }
        int k = sc.nextInt();
        System.out.println(kthDistinct(arr, k));
        sc.close();
    }
}
