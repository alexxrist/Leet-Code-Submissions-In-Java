/* You are given two non-empty linked lists representing two non-negative integers.
The digits are stored in reverse order, and each of their nodes contains a single digit.
Add the two numbers and return the sum as a linked list.
*/


// Definition for singly-linked list.
public class ListNode {
    int val;
    ListNode next;
    ListNode() {}
    ListNode(int val) {this.val = val;}
    ListNode(int val, ListNode next) { this.val = val; this.next = next; }
};

class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode tmp1 = l1;
        ListNode tmp2 = l2;

        ListNode temp = new ListNode(0); // We use a dummy temporary, so that we can access the result later
        ListNode result = temp;
        int carriage = 0; // In case the addition of the two digits are >= 10, we need to get the carry for the next addition
        while(tmp1 != null || tmp2 != null) {
            int val1 = (tmp1 != null) ? tmp1.val : 0; //If we finished with one of the lists, we just use number 0 for simplicity
            int val2 = (tmp2 != null) ? tmp2.val : 0;

            int value = (val1 + val2 + carriage) % 10; // The last digit goes into the value. The most important one goes to the carry
            carriage = (val1 + val2 + carriage) / 10;
            temp.next = new ListNode(value); // We create a new node with the value

            temp = temp.next;
            tmp1 = (tmp1 != null) ? tmp1.next : null; // We move these pointers, if they are not null
            tmp2 = (tmp2 != null) ? tmp2.next : null;
        }
        if(carriage == 1) {
            temp.next = new ListNode(1); // In case a carriage remains from the last addition, we just create a new node with 1 as a val
        }

        return result.next;
    }
}

