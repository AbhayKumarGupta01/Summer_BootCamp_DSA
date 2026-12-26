import java.util.*;
public class ToggleLightBulbs {
    public static List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        boolean arr[] = new boolean[101];
        for (int bulb : bulbs) {
            arr[bulb] = !arr[bulb];
        }
        List<Integer> list = new ArrayList<>();
        for (int i = 1; i <= 100; i++) {
            if (arr[i]) {
                list.add(i);
            }
        }
        return list;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        List<Integer> bulbs = new ArrayList<>();
        for (int i = 0; i < n; i++) {
            bulbs.add(sc.nextInt());
        }
        System.out.println(toggleLightBulbs(bulbs));
        sc.close();
    }
}