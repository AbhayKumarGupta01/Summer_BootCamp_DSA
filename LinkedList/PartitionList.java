
import java.util.*;

public class PartitionList {
    public ListNode partition(ListNode head, int x) {
        ListNode temp = head;
        ListNode new_list = new ListNode(0);
        ListNode new_list2 = new ListNode(0);
        ListNode tail1 = new_list;
        ListNode tail2 = new_list2;

        while (temp != null) {
            if (temp.val < x) {
                tail1.next = temp;
                tail1 = tail1.next;
            } else {
                tail2.next = temp;
                tail2 = tail2.next;
            }
            temp = temp.next;
        }

        tail2.next = null;
        tail1.next = new_list2.next;
        return new_list.next;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        ListNode head = null, tail = null;

        for (int i = 0; i < n; i++) {
            int val = sc.nextInt();
            ListNode newNode = new ListNode(val);

            if (head == null) {
                head = newNode;
                tail = newNode;
            } else {
                tail.next = newNode;
                tail = newNode;
            }
        }

        int x = sc.nextInt();
        PartitionList obj = new PartitionList();
        ListNode result = obj.partition(head, x);

        while (result != null) {
            System.out.print(result.val);
            if (result.next != null) System.out.print(" -> ");
            result = result.next;
        }
        sc.close();
    }
}

class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) { this.val = val; }
    ListNode(int val, ListNode next) {
        this.val = val;
        this.next = next;
    }
}
