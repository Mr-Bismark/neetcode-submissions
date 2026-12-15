/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */
class Solution {
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        
        //ArrayList to store the numbers or a stack
        //ArrayList to store the digits
        

        //Create stacks
        Deque<String> l1Digits = new ArrayDeque<>();
        Deque<String> l2Digits = new ArrayDeque<>();

        //Temp heads
        ListNode current = l1;

        //Push vals to stacks
        while(current != null){
            l1Digits.push(String.valueOf(current.val));
            current = current.next;
        }

        current = l2;
        while(current != null){
            l2Digits.push(String.valueOf(current.val));
            current = current.next;
        }

        //Pop stacks to string
        String dig = "";
        while(!(l1Digits.isEmpty())){
            dig += l1Digits.pop();
        }
        java.math.BigInteger sum = new java.math.BigInteger(dig);

        dig = "";
        while(!(l2Digits.isEmpty())){
            dig += l2Digits.pop();
        }

        sum = sum.add(new java.math.BigInteger(dig));

        //Store sum in arrayList
        List<Integer> sumDig = new ArrayList<>();
        // while( sum >= 0){
        //     sumDig.add(sum % 10);
        //     sum /= 10;
        // }
        while (sum.compareTo(java.math.BigInteger.ZERO) > 0) {
            sumDig.add(sum.remainder(java.math.BigInteger.TEN).intValue());
            sum = sum.divide(java.math.BigInteger.TEN);
        }


        //Create final List from arrayList

        // if(sumDig.size() == 0){
        //     return null;
        // }
        if (sumDig.size() == 0) {
            return new ListNode(0);
        }

        ListNode newHead = new ListNode(sumDig.get(0));
        current = newHead;
        for(int i = 1; i < sumDig.size(); i++){
            current.next = new ListNode(sumDig.get(i));
            current = current.next;
        }

        //Return new Head;
        return newHead;


    }
}
