import java.util.Scanner;

public class MinimumBuckets {
    public int minimumBuckets(String hamsters) {
        char arr[] = hamsters.toCharArray();
        int count = 0;
        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == 'H') {
                if (i > 0 && arr[i - 1] == 'B') {
                    continue;
                }
                if (i + 1 < arr.length && arr[i + 1] == '.') {
                    arr[i + 1] = 'B';
                    count++;
                } 
                else if (i > 0 && arr[i - 1] == '.') {
                    arr[i - 1] = 'B';
                    count++;
                } 
                else {
                    return -1;
                }
            }
        }
        return count;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String hamsters = sc.nextLine();
        MinimumBuckets obj = new MinimumBuckets();
        System.out.println(obj.minimumBuckets(hamsters));
        sc.close();
    }
}
