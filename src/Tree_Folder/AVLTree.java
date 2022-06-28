package Tree_Folder;

import Graph_Folder.DIY_printer_graph;
import Graph_Folder.Edge_G;
import Graph_Folder.Node_G;

import java.io.IOException;
import java.time.Instant;
import java.util.LinkedList;

public class AVLTree {


    public Node_T superiorNode;


    //---------------------------------------------------------------------CONSTRUCTOR
    public AVLTree() {
    }

    //TODO refactor name
    int max(int a, int b) {
        return Math.max(a, b);
    }

    int getHeight(Node_T nodee){
        if( nodee != null){
            return nodee.height;
        }else{
            return -1;
        }
    }

    private void updateHeight(Node_T node) {
        int leftChildHeight = getHeight(node.left);
        int rightChildHeight = getHeight(node.right);
        node.height = max(leftChildHeight, rightChildHeight) + 1;
    }


    private Node_T rotateRight(Node_T node) {
        Node_T leftChild = node.left;

        node.left = leftChild.right;
        leftChild.right = node;

        updateHeight(node);
        updateHeight(leftChild);

        return leftChild;
    }

    private Node_T rotateLeft(Node_T node) {
        Node_T rightChild = node.right;

        node.right = rightChild.left;
        rightChild.left = node;

        updateHeight(node);
        updateHeight(rightChild);

        return rightChild;
    }

    int getBalanceFactor(Node_T N) {
        if (N == null) {
            return 0;
        }else {
            return getHeight(N.right) - getHeight(N.left);
        }
    }


    private Node_T rebalance(Node_T node) {
        int balanceFactor = getBalanceFactor(node);

        // Left-heavy?
        if (balanceFactor < -1) {
            if (getBalanceFactor(node.left) <= 0) {    // Case 1
                // Rotate right
                node = rotateRight(node);
            } else {                                // Case 2
                // Rotate left-right
                node.left = rotateLeft(node.left);
                node = rotateRight(node);
            }
        }

        // Right-heavy?
        if (balanceFactor > 1) {
            if (getBalanceFactor(node.right) >= 0) {    // Case 3
                // Rotate left
                node = rotateLeft(node);
            } else {                                 // Case 4
                // Rotate right-left
                node.right = rotateRight(node.right);
                node = rotateLeft(node);
            }
        }

        return node;
    }

    public void insertNode(int id, String name, String language, String cost, int timestamp) {
        superiorNode = insertNode(id, name, language, cost, timestamp, superiorNode);
    }

    Node_T insertNode(int id, String name, String language, String cost, int timestamp, Node_T node) {

        if (node == null) {
            node = new Node_T(id, name, language, cost, timestamp);

        } else if (timestamp < node.timestamp) {
            node.left = insertNode(id, name, language, cost, timestamp, node.left);

        } else if (timestamp > node.timestamp) {
            node.right = insertNode(id, name, language, cost, timestamp, node.right);
        }

        return rebalance(node);
    }

    public void printTree(Node_T node){
        if(node.left != null){
            printTree(node.left);
        }
        System.out.println(node.timestamp);
        if(node.right != null){
            printTree(node.right);
        }
    }
    //---------------------------------------------------------------------SHOW SORTED TREE
    public void printTreeNodes(){
        printTreeNodes(this.superiorNode);
    }
    private void printTreeNodes(Node_T node){
        if(node.left != null){
            printTreeNodes(node.left);
        }
        DIY_printer_tree.printNodeTime(node);
        if(node.right != null){
            printTreeNodes(node.right);
        }
    }

    //---------------------------------------------------------------------SEARCH FOR A NODE

    public void searchForNode(int time){
        searchForNode(this.superiorNode, time);
    }
    public void searchForNode(Node_T node, int time){
        if(node.left == null && node.right== null){
            System.out.println("NO ALGORITHM FOUND\n");
        }else {
            if (node.timestamp > time) {
                if(node.left != null) {
                    searchForNode(node.left, time);
                }

            } else if (node.timestamp < time) {
                if(node.right != null) {
                    searchForNode(node.right, time);
                }
            } else {
                System.out.println("An algorithm was found... " + node.id + ") " + node.name +"\n");

            }
        }
    }


    //----------------------------------------------------------------------SEARCH A RANGE

    public void searchARange(int min, int max){
        searchARange(superiorNode, min, max);
    }

    private void searchARange(Node_T node, int min, int max){
        if(node != null && node.timestamp > min && node.timestamp > max){
            searchARange(node.left, min, max);

        }else if(node != null && node.timestamp < max && node.timestamp < min){
            searchARange(node.right, min, max);

        }else if(node != null){

            System.out.println( node.id + ") " + node.name +" -> " +node.timestamp);

            if(node.left != null) searchARange(node.left, min, node.timestamp);

            if(node.right != null) searchARange(node.right, node.timestamp, max);
        }
    }

    //---------------------------------------------------------------------ERASE NODE
    public Node_T eraseNode_T(Node_T node , int id, Node_T parent, int left_or_right){  //1 = left, 2 = right

        if(node.id != id){
            if(node.left != null) eraseNode_T(node.left, id, node, 1);
            if(node.right != null) eraseNode_T(node.right,  id, node, 2);
        }else {
            //if the id is equal we have to remove it
            if(node.left == null && node.right == null){

                if(left_or_right == 1){
                    parent.left = null;
                }else if(left_or_right == 2){
                    parent.right = null;
                }

                node = null;
            }else if(node.right != null){
                changeNodes(successor(node), node);
                node.right = eraseNode_T(node.right, node.id, node, 2);
            }else{
                changeNodes(predecessor(node), node);
                node.left = eraseNode_T(node.left, node.id, node, 1);
            }
        }
        return node;
    }

    private Node_T successor(Node_T Succesor){
        Succesor = Succesor.right;
        while(Succesor.left != null){
            Succesor = Succesor.left;
        }
        return Succesor;
    }

    private Node_T predecessor(Node_T Predecessor){
        Predecessor = Predecessor.left;

        while(Predecessor.right != null){
            Predecessor = Predecessor.right;
        }
        return Predecessor;
    }

    private void changeNodes(Node_T final_node, Node_T erased_node){

        erased_node.id = final_node.id;
        erased_node.name = final_node.name;
        erased_node.timestamp = final_node.timestamp;
        erased_node.cost = final_node.cost;
        erased_node.language = final_node.language;
    }


}
