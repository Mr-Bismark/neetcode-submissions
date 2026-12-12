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
    public void reorderList(ListNode head) {

   
        if(head == null){
            return;
        }

        //Create arraylist
        List<ListNode> nodes = new ArrayList<>();
        ListNode cur = head;

        //Fill arraylist with nodes
        while(cur != null){
            nodes.add(cur);
            cur = cur.next;
        }

        int i = 0, j = nodes.size() - 1; // i starts front; j starts from end
        while(i < j){
            nodes.get(i).next = nodes.get(j);
            i++;
            
            if(i >= j ){
                break;
            }
            nodes.get(j).next = nodes.get(i);
            j--; 
        }

        nodes.get(i).next = null;
    }
}
