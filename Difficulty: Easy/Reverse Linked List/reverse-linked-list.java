/* Structure of Linked List Node
class Node {
    int data;
    Node next;
    Node(int x) {
        data = x;
        next = null;
    }
}
*/

class Solution {
    Node reverseList(Node head) {
        Node prev = null;
        Node curr = head;

        while (curr != null) {
            Node nextNode = curr.next; // save remaining list
            curr.next = prev;          // reverse pointer
            prev = curr;               // advance prev
            curr = nextNode;           // advance curr
        }

        return prev;
    }
}