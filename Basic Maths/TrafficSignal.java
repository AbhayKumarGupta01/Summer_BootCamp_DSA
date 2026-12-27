import java.util.*;

public class TrafficSignal {
    public String trafficSignal(int timer) {
        if (timer == 0) {
            return "Green";
        } else if (timer == 30) {
            return "Orange";
        } else if (timer > 30 && timer <= 90) {
            return "Red";
        } else {
            return "Invalid";
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int timer = sc.nextInt();

        TrafficSignal obj = new TrafficSignal();
        System.out.println(obj.trafficSignal(timer));

        sc.close();
    }
}