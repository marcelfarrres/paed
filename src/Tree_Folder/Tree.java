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

    public boolean addNode(Node_T sourceNode, Node_T NodeToIntroduce){

        if(sourceNode.left == null){
            sourceNode.left = NodeToIntroduce;
            return true;
        }else if(sourceNode.right == null){
            sourceNode.right = NodeToIntroduce;
            return true;
        }else{
            boolean added_left = addNode(sourceNode, sourceNode.left);
            if(!added_left) {
                addNode(sourceNode, sourceNode.right);

            }
        }
        return false;
    }





    public void printTree(Node_T node) {
        //create a linkedlist in order to store the nodes that will be analyzed in the future
        LinkedList<Node_T> queue = new LinkedList();
        queue.add(node);
        int num_spaces = totalNodes;
        String spaces;
        int counter = 0;

        int[] number_of_spaces = {totalNodes*3/8, totalNodes/4, totalNodes/8, totalNodes/8, totalNodes/16, totalNodes/16, totalNodes/16, totalNodes/16, totalNodes/16, totalNodes/16, totalNodes/16, totalNodes/16, totalNodes/16, totalNodes/16, totalNodes/16, totalNodes/16, totalNodes/16};
        spaces = String.format("%1$"+number_of_spaces[counter] +"s", "");
        String[] enters = {"\n", "\n", "\n", "", "\n", "", "", "", "", "", "" , "" , "" , "" , "" , "" , "" , "" , "" , "" , "" , "" , "" , "" };

        System.out.print(spaces + node.name);

        //while there are nodes inside the linkedlist..
        while(queue.size() != 0){
            counter++;
            System.out.print(enters[counter]);
            spaces = String.format("%1$"+number_of_spaces[counter] +"s", "");

            Node_T main_node = queue.poll();
            Node_T node_left = main_node.left;
            if(node_left != null) {
                System.out.print(spaces + node_left.name);
                queue.add(node_left);
            }

            Node_T node_right = main_node.right;
            if(node_right != null) {
                System.out.print(spaces + node_right.name);
                queue.add(node_right);
            }
        }
    }
}
