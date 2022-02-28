import org.w3c.dom.Node;

import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Main {

    public static void printMainMenu(){
        System.out.print(".* LinkedTree *.");
        System.out.println(" ");
        System.out.println("1. Followers (Graphs)");
        System.out.println("2. TO BE SPECIFIED");
        System.out.println("3. TO BE SPECIFIED");
        System.out.println("4. TO BE SPECIFIED");
        System.out.println(" ");
        System.out.println("5. Exit");
        System.out.println(" ");
        System.out.println("Choose an option:");


    }

    public static void printFollowersMenu(){
        System.out.println("\tA. Explore the network");
        System.out.println("\tB. Suggest users");
        System.out.println("\tC. Contextualize drama");
        System.out.println("\tD. Networking");
        System.out.println(" ");
        System.out.println("\tE. Go back");
        System.out.println(" ");
        System.out.println("\tWhat functionality do you want to run?");
    }





    public static void main(String[] args) throws IOException {

        //variables
        BufferedReader reader =new BufferedReader(new InputStreamReader(System.in));
        int main_menu_option = 0;
        char followers_menu_option = 'p';



        System.out.println();

        List<Node_M> listNodes = new ArrayList<>();
        String[] interests ={ "Intersest1", "Interest2", "Intersest3", "Interest4", "Intersest5" };
        Node_M firstNode = new Node_M (1, "NameNode1", "aliasNode1", interests);
        Node_M secondNode = new Node_M (2, "NameNode2", "aliasNode2", interests);
        listNodes.add(firstNode);
        listNodes.add(secondNode);
        listNodes.get(0).setInterest("alberto",1);



        System.out.println(listNodes.get(0).getOneInterest(1));
        System.out.println(listNodes.get(1).getOneInterest(1));

        Edge_M edge12 = new Edge_M( secondNode, 68, 68);

        firstNode.setNewEdge(edge12, 0);
        System.out.println(firstNode.getNameEdge(0));


        while(main_menu_option != 5) {
            printMainMenu();
            main_menu_option = Integer.parseInt(reader.readLine());
            switch (main_menu_option) {
                case 1:
                    while (followers_menu_option != 'E') {
                        printFollowersMenu();
                        followers_menu_option = (char)reader.read();
                        switch (followers_menu_option) {
                            case 'A':
                                //code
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

                        }
                    }

                    break;
                case 2:
                    //code
                    break;
                case 3:
                    //code
                    break;
                case 4:
                    //code
                    break;


            }

        }
    }

}

