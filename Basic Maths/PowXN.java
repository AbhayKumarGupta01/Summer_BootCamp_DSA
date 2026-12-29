import java.util.Scanner;
public class PowXN {
    public double myPow(double x, int n) {
        long power = n;
        if (power < 0) {
            power = -power;
        }
        double result = 1.0;
        while (power > 0) {
            if (power % 2 == 1) {
                result *= x;
            }
            x *= x;
            power /= 2;
        }
        if (n < 0) {
            result = 1 / result;
        }
        return result;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double x = sc.nextDouble();
        int n = sc.nextInt();
        PowXN obj = new PowXN();
        System.out.println(obj.myPow(x, n));
        sc.close();
    }
}