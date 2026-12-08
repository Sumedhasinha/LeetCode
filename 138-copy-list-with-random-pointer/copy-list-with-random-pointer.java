/*
// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}
*/

class Solution {
    public Node copyRandomList(Node head) {
        if(head == null) return null;

        HashMap<Node , Node> map = new HashMap<>();
        Node temp = head;
        map.put(head , new Node(head.val));

        while(temp != null){ 
        if (temp.next != null) {
    if (!map.containsKey(temp.next)) {
        map.put(temp.next, new Node(temp.next.val));
       }
        map.get(temp).next = map.get(temp.next);
      }
      if(temp.random != null){
        if(!map.containsKey(temp.random)){
            map.put(temp.random, new Node(temp.random.val));
        }
        map.get(temp).random = map.get(temp.random);
        }
      temp = temp.next;
        }

    
      return map.get(head);

    }
        
        
    }
