package com.mycompany.csc229_bst_example;
/**
 *
 * @author MoaathAlrajab
 */
import java.util.LinkedList;
import java.util.Queue;

public class BinarySearchTree {
    private BstNode root;

    public boolean isEmpty() {
        return (this.root == null);
    }

    public void insert(Integer data) {

        System.out.print("[input: " + data + "]");
        if (root == null) {
            this.root = new BstNode(data);
            System.out.println(" -> inserted: " + data);
            return;
        }
        insertNode(this.root, data);
        System.out.print(" -> inserted: " + data);
        System.out.println();
    }

    private BstNode insertNode(BstNode root, Integer data) {

        BstNode tmpNode = null;
        System.out.print(" ->" + root.getData());
        if (root.getData() >= data) {
            System.out.print(" [L]");
            if (root.getLeft() == null) {
                root.setLeft(new BstNode(data));
                return root.getLeft();
            } else {
                tmpNode = root.getLeft();
            }
        } else {
            System.out.print(" [R]");
            if (root.getRight() == null) {
                root.setRight(new BstNode(data));
                return root.getRight();
            } else {
                tmpNode = root.getRight();
            }
        }
        return insertNode(tmpNode, data);
    }

    public void inOrderTraversal() {
        doInOrder(this.root);
    }

    private void doInOrder(BstNode root) {
            // this checks if the node exists
        if (root != null) {
            doInOrder(root.getLeft());
                //looks at the left side of the tree
            System.out.print(root.getData() + " ");
                //this prints the current node
            doInOrder(root.getRight());
                // this looks at the right side of the tree
        }
    }
        public void preOrderTraversal() {
        doPreOrder(this.root);
    }
        private void doPreOrder(BstNode root) {
            if (root != null) {
                // this checks if the node exists
                System.out.print(root.getData() + " ");
                    // prints the current node first
                doPreOrder(root.getLeft());
                    // visits the left side
                doPreOrder(root.getRight());
                    // visits the right side
            }
        }

    public Integer findHeight() {
        //finding the height from the root
        return findHeight(this.root);
    }
    private int findHeight(BstNode root) {
        if (root == null) {
            return -1;
            // this makes it return -1 if the tree is empty
        }
        int leftHeight = findHeight(root.getLeft());
        int rightHeight = findHeight(root.getRight());
            //these find the height of the left and the right sides
        return 1 + Math.max(leftHeight, rightHeight);
            //this returns the greater height and adds 1
    }

    

    public int getDepth(BstNode node) {
        BstNode current = this.root;
        int depth = 0;
            //starts at the root with a depth of 0
        if (node == null) {
            return -1;
        }
            //this checks if the node is null

        while (current != null) {
            //this searches through the tree
            if (current == node) {
                return depth;
            } // this returns the depth if the node is found
            if (node.getData() <= current.getData()) {
                current = current.getLeft();
                // move left if the value is smaller or equal
            } else {
                current = current.getRight();
            } //moves right if the value is greater
            depth++;
        } //increases the depth as we move down
        return -1;
    } //this is what is returned if the node wasn't found
    
   public void print() {
       System.out.println("\n==== BST Print ===== \n");
        print("", root, false);
        //starts printing from the root
    }
    private void print(String prefix, BstNode node, boolean isLeft) {
        // this checks if the node exists
        if (node != null) {
            System.out.println(prefix + (isLeft ? "|--" : "\\--") + node.getData());
                // this prints the current node with its branch
            print(prefix + (isLeft ? "|  " : "  "), node.getLeft(), true);
                // this prints the left side of the tree
            print(prefix + (isLeft ? "|  " : "  "), node.getRight(), false);
                // this prints the right side of the tree
        }
    }


}
