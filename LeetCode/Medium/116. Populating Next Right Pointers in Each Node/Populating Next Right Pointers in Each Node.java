/*
// Definition for a Node.
class Node {
    public int val;
    public Node left;
    public Node right;
    public Node next;

    public Node() {}
    
    public Node(int _val) {
        val = _val;
    }

    public Node(int _val, Node _left, Node _right, Node _next) {
        val = _val;
        left = _left;
        right = _right;
        next = _next;
    }
};
*/

class Solution {
    public Node connect(Node root) {
        con(root, null);
        return root;
    }

    public void con(Node root, Node parent) {
        if(root == null) {
            return;
        }

        if(parent != null) {
            if(root == parent.left) {
                root.next = parent.right;
            } else {
                if(parent.next == null) {
                    root.next = null;
                } else {
                    root.next = parent.next.left;
                }
            }
        }
        con(root.left, root);
        con(root.right, root);
    }
}