/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */

     // public boolean hasCycle(ListNode head) {

    //     HashMap<ListNode, Integer> hash = new HashMap<>();
        
    //     ListNode temp = head;

    //     while(temp != null){

    //     if(hash.getOrDefault(temp,0) > 1){
    //         return true;
    //     }

    //     hash.put(temp,hash.getOrDefault(temp,0)+1);
    //     temp = temp.next;
    //     }
    //     return false;
    // }
public class Solution {
    public boolean hasCycle(ListNode head){
     
     ListNode slow = head;
     ListNode fast = head;

     while( slow != null && fast != null && fast.next!= null){
    
       slow = slow.next;
       fast = fast.next.next;

       if(slow == fast) return true;
     }

     return false;
    }
}