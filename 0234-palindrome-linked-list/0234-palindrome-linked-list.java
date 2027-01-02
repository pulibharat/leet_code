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
 import java.util.*;
class Solution {
    // public boolean isPalindrome(ListNode head) {
        
//         Stack<Integer> st = new Stack<>();
//         ListNode temp = head;
        
//         while(temp != null){
//             st.push(temp.val);
//             temp = temp.next;
//         }

//         temp = head;
//         while(temp != null){

//             if(temp.val == st.pop()){
//                 temp = temp.next;
//             }
//             else{
//                 return false;
//             }
//         }
        
//         return true;

//     }
// }

 
    public ListNode reverse(ListNode head){
        
        ListNode temp = head;
        ListNode prev = null;
        ListNode front = null;
        while(temp != null){
            front = temp.next;
            temp.next = prev;
            prev = temp;
            temp = front;
        }
        return prev;
    }
    
    public boolean isPalindrome(ListNode head) {
        // code here
        ListNode slow = head;
        ListNode fast = head;
        ListNode temp = head;
        
        //finfing middle
        
        while(fast.next != null && fast.next.next != null){
            slow = slow.next;
            fast = fast.next.next;
        }
        
        // reversing
        ListNode newhead = reverse(slow.next);
        ListNode temp1 = newhead;
        
        while(temp1 != null){
             
             if(temp.val == temp1.val){
                 temp = temp.next;
                 temp1 = temp1.next;
             }
             else{
                 return false;
             }
        }
        return true;
    }
}