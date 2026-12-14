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
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode cur = head;

        //Create arraylist
        List<ListNode> nodes = new ArrayList<>();

        while(cur != null){
            nodes.add(cur);
            cur = cur.next;
        }

        //Find nth node from back;

        int wanted = nodes.size() - n;

        if(wanted <= 0){
            if( wanted == 0){
                return nodes.get(0).next;
            }
            if( wanted < 0){
                return null;
            }
        }
        ListNode prev = nodes.get(wanted - 1);
        ListNode target = nodes.get(wanted);
        prev.next = target.next;
        return nodes.get(0);  
        }
    }

