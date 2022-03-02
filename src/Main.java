

import java.io.FileReader;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.HashMap;
import java.util.Iterator;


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

    public static String removeLastCharacter(String str) {
        String result = null;
        if ((str != null) && (str.length() > 0)) {
            result = str.substring(0, str.length() - 1);
        }
        return result;
    }

    // DFS algorithm

    private boolean visited[];

    void DFS(Node_M Node_working) {
        visited[Node_working.getId()] = true;
        System.out.println(Node_working.getName() + ": " + Node_working.getAlias());

        Iterator<Integer> ite = adjLists[vertex].listIterator();
        while (ite.hasNext()) {
            int adj = ite.next();
            if (!visited[adj])
                DFS(adj);
        }
    }

    public static void main(String[] args) throws IOException {

        //variables
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int main_menu_option = 0;
        char followers_menu_option = 'p';

        //nodes list declaration
        HashMap<String, Node_M> listNodes = new HashMap<>();



        //read values from the text file
        try {
            BufferedReader in = new BufferedReader( new FileReader("C:\\Users\\marce\\Desktop\\FileL.txt"));

            //we define a variable to store the info of a user all in the same String
            String str;
            int numUsers = 0;
            //read the number of users and pass to "int"
            String index_loop = in.readLine();
            try{
                numUsers = Integer.parseInt(index_loop);
                //System.out.println(numUsers);
            }
            catch (NumberFormatException ex){
                ex.printStackTrace();
            }
            //we define an array of strings to store the all the user info provided
            //uis = User Info Separated
            String[] uis;

            //we define an array of string to store the interests of a single user
            String[] interests;

            for (int i = 0; i < numUsers; i++) {

                //we scan a user and all his info separated by ";"
                //we add a "space" of each line to avoid errors when reading the file
                str = in.readLine() + " ";
                //uis = User Info Separated
                uis = str.split(";");

                interests = uis[3].split(",");

                //we remove the extra space we added before to avoid errors
                if(interests[interests.length - 1].charAt(interests[interests.length - 1].length()-1) == ' '){
                    interests[interests.length - 1] = removeLastCharacter(interests[interests.length - 1]);
                }

                //we introduce the info created into a new node inside the list of nodes

                listNodes.put(uis[0], new Node_M( Integer.parseInt(uis[0]), uis[1], uis[2], interests));


                /*
                System.out.print(uis[0] + ", " + uis[1] + ", " + uis[2] + ", ");
                if(interests.length > 1){
                    System.out.print("INTERESTS: ");
                }
                for (String interest : interests) System.out.print(interest + ", ");
                System.out.println(" ");
                */ //printing the input data
            }
            //printing the nodes and first interst
            //for(Node_M sn : listNodes.values()) System.out.println(sn.getId() + ", " + sn.getName() + ", " + sn.getAlias() + ", " + sn.getOneInterest(0));

            //lets read the interations now -------------------------------------------------------------------------------------------

            index_loop = in.readLine();
            try{
                numUsers = Integer.parseInt(index_loop);
                //System.out.println(numUsers);
            }
            catch (NumberFormatException ex){
                ex.printStackTrace();
            }
            
            int[] interactions = new int[4];
            for (int i = 0; i < numUsers; i++) {

                //we scan a user and all his info separated by ";"
                //we add a "space" of each line to avoid errors when reading the file
                str = in.readLine() + " ";
                //uis = User Info Separated
                uis = str.split(";");

                //we remove the extra space we added before to avoid errors
                if(uis[uis.length - 1].charAt(uis[uis.length - 1].length()-1) == ' '){
                    uis[uis.length - 1] = removeLastCharacter(uis[uis.length - 1]);
                }

                //transform the string to ints as they are all numbers
                for(int o = 0; o < uis.length; o++){
                    interactions[o] = Integer.parseInt(uis[o]);
                }

                //store the interaction into Edges
                listNodes.get(uis[0]).setNewEdge(new Edge_M( listNodes.get(uis[1]) , interactions[2], interactions[3]) );

                /*
                System.out.print(interactions[0] + ", " + interactions[1] + ", " + interactions[2] + ", " + interactions[3] + "\n");
                */ //printing the input data

            }


            in.close();

        } catch (IOException e) {
            System.out.println("File Read Error");
        }

        //print the Nodes and the Edges
        for(Node_M sn : listNodes.values()) {
            System.out.print(sn.getId() + ", " + sn.getName() + ", " + sn.getAlias());
            for(String interest : sn.getInterests()) System.out.print(", " + interest);
            System.out.print("\n    Following:");
            for(Edge_M interaction : sn.getEdges()) System.out.print(" " + interaction.getFollowing().getName());
            System.out.println("\n");

        }

        System.out.println();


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

