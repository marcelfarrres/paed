package Tree_Folder;

import Graph_Folder.DIY_printer_graph;
import Graph_Folder.Edge_G;
import Graph_Folder.Node_G;

import java.util.LinkedList;

public class Tree {


    public Node_T superiorNode;
    public int totalNodes;


    public Tree(Node_T superiorNode) {
        this.superiorNode = superiorNode;

        this.totalNodes = 0;

    }

    //----------------------------------------------------------------------------ADDNODE - sorted by ID in order to easy to find

    public void addNode(Node_T sourceNode, Node_T NodeToIntroduce){
        //we first choose the direction (left, right) depending of the ID of the Node
        if(NodeToIntroduce.timestamp < sourceNode.timestamp){
            //then, depending on if it has a value we introduce the new node or not
            if(sourceNode.left == null){
                sourceNode.left = NodeToIntroduce;
            }else {
                addNode(sourceNode.left, NodeToIntroduce);
            }
        }else{
            if(sourceNode.right == null) {
                sourceNode.right = NodeToIntroduce;
            }else{
                addNode(sourceNode.right, NodeToIntroduce);
            }
        }
    }

    //-----------------------------------------------------------------ERASE NODE

    public Node_T eraseNode_T(Node_T node , int id){

        if(node.id > id){
            //if the id is smaller than the one we are analysing we recursive call using left side
            eraseNode_T(node.left, id);
        }else if (node.id < id){
            //if the id is bigger, we go to the right side of the node
            eraseNode_T(node.right, id);
        }else {
            //if the id is equal we have to remove it
            if(node.left == null && node.right == null){
                node = null;
            }else if(node.right != null){
                changeNodes(successor(node), node);
                node.right = eraseNode_T(node.right, node.id);
            }else{
                changeNodes(predecessor(node), node);
                node.left = eraseNode_T(node.left, node.id);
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

    //-----------------------------------------------------------------SHOW SORTED TREE


    public void printTreeNodes(Node_T node){
        if(node.left != null){
            printTreeNodes(node.left);
        }
        System.out.println(node.timestamp);
        if(node.right != null){
            printTreeNodes(node.right);
        }
    }

    //-----------------------------------------------------------------SEARCH FOR A NODE

    public void searchForNode(Node_T node, int time){
        if(node.timestamp < time){
            //then, depending on if it has a value we introduce the new node or not

                searchForNode(node.left, time);

        }else if(node.timestamp > time){

                searchForNode(node.right, time);

        }else {
            System.out.println("An algorithm was found... " + node.id + ") " + node.name);
        }
    }

    //-----------------------------------------------------------------PRINT_TREE
    private void print2DUtil(Node_T root, int space)
    {
        // Base case
        if (root == null)
            return;

        // Increase distance between levels
        space += totalNodes;

        // Process right child first
        print2DUtil(root.right, space);

        // Print current node after space
        // count
        System.out.print("\n");
        for (int i = totalNodes; i < space; i++)
            System.out.print(" ");
        System.out.print(root.timestamp + "\n");

        // Process left child
        print2DUtil(root.left, space);
    }
    // Wrapper over print2DUtil()
    public void print2D(Node_T root)
    {
        // Pass initial space count as 0
        print2DUtil(root, 0);
    }





}
