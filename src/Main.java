import Graph_Folder.DIY_printer_graph;
import Graph_Folder.Graph;
import Graph_Folder.ReadFile_G;
import Tree_Folder.Node_T;
import Tree_Folder.Tree;

import java.io.*;
import java.util.*;


public class Main  {


    public static final String FILE_NAME_GRAPH = "dagS";
    public static final String FILE_NAME_TREE = "treeXXS";

    public static void main(String[] args) throws IOException {

        //variables
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int main_menu_option = 0;
        char followers_menu_option = 'p';
        char feed_menu_option = 'p';

        //initialize the graph
        ReadFile_G readf = new ReadFile_G(FILE_NAME_GRAPH);
        Graph graph = readf.getGraph();


        System.out.println();
        Scanner scanner = new Scanner(System.in);


        //tree lab
        Tree tree = new Tree(new Node_T(1,"superiorNODE", "y","y", 3));
        tree.superiorNode.left = new Node_T(2,"HOLA", "y","y", 3);
        tree.superiorNode.right = new Node_T(3,"ADIOS", "y","y", 3);

        tree.superiorNode.left.left = new Node_T(4,"AAAA", "y","y", 3);
        tree.superiorNode.left.right = new Node_T(5,"BBBB", "y","y", 3);
        tree.superiorNode.right.left = new Node_T(6,"CCCC", "y","y", 3);
        tree.superiorNode.right.right = new Node_T(7,"DDDD", "y","y", 3);
/*
        tree.superiorNode.left.left.left = new Node_T(4,"1111", "y","y", 3);
        tree.superiorNode.left.left.right = new Node_T(4,"2222", "y","y", 3);
        tree.superiorNode.left.right.left = new Node_T(4,"3333", "y","y", 3);
        tree.superiorNode.left.right.right = new Node_T(4,"4444", "y","y", 3);
        tree.superiorNode.right.left.left = new Node_T(4,"5555", "y","y", 3);
        tree.superiorNode.right.left.right = new Node_T(4,"6666", "y","y", 3);
        tree.superiorNode.right.right.left = new Node_T(4,"7777", "y","y", 3);
        tree.superiorNode.right.right.right = new Node_T(4,"8888", "y","y", 3);



 */

        tree.totalNodes = 16;
        tree.addNode(tree.superiorNode, new Node_T(4,"1111", "y","y", 3));
        tree.printTree(tree.superiorNode);
        System.out.println("\n\n\n\n\n\n");





        do {
            DIY_printer_graph.printMainMenu();
            main_menu_option = Integer.parseInt(reader.readLine());
            switch (main_menu_option) {
                case 1:
                    do {
                        DIY_printer_graph.printFollowersMenu();
                        followers_menu_option = scanner.next().charAt(0);
                        switch (followers_menu_option) {
                            case 'A':
                                System.out.println("\n\tThe user who follows the most accounts is:\n");
                                DIY_printer_graph.printNode(readf.getMostfollowing());
                                System.out.println("");
                                graph.BFS_notConnected(readf.getMostfollowing());
                                break;
                            case 'B':
                                System.out.print("\nEnter your identifier: ");
                                graph.recommendUsersFiller( scanner.nextInt(), 5);

                                break;
                            case 'C':
                                graph.contDrama(readf.getMostfollowing());
                                System.out.println();
                                break;
                            case 'D':
                                //code
                                break;

                        }
                    }while (followers_menu_option != 'E');

                    break;
                case 2:
                    do {
                        DIY_printer_graph.printFeedMenu();
                        feed_menu_option = scanner.next().charAt(0);
                        switch (followers_menu_option) {
                            case 'A':

                                break;
                            case 'B':
                                //code
                                break;
                            case 'C':
                                //code
                                break;
                            case 'D':
                                //code
                                break;
                            case 'E':
                                break;

                        }
                    }while (feed_menu_option != 'F');
                    break;
                case 3:
                    //code
                    break;
                case 4:
                    //code
                    break;


            }

        }while(main_menu_option != 5);
    }

}

