import java.io.FileReader;
import java.io.IOException;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.*;


public class Main {

    //constant filename
    public static final String FILE_NAME = "FileL";

    public static void printMainMenu(){
        System.out.print(".* LinkedTree *.");
        System.out.println(" ");
        System.out.println("1. Followers (Graphs)");
        System.out.println("2.  Feed (Trees)");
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
        System.out.println("\tD. Networking\n");
        System.out.println("\tE. Go back\n");
        System.out.println("\tWhat functionality do you want to run?");
    }

    public static void printFeedMenu(){
        System.out.println("\tA. Add algorithm");
        System.out.println("\tB. Remove algorithm");
        System.out.println("\tC. List algorithms");
        System.out.println("\tD. Search by timestamp (exact)");
        System.out.println("\tE. Search by timestamp (range)\n");
        System.out.println("\tF. Go back\n");
        System.out.println("\tWhat functionality do you want to run?");
    }

    public static String removeLastCharacter(String str) {
        String result = null;
        if ((str != null) && (str.length() > 0)) {
            result = str.substring(0, str.length() - 1);
        }
        return result;
    }

    //declaration of the array and hashmap
    public static boolean[] visited;
    public static Map<String, Node_M> listNodes = new HashMap<>();

    //DFS algorithms---------------------------------------------------------------------------------------------------------
    public static void DFS(Node_M node) {
        //set the Node to visited using the id of itself in the array Visited
        if(!visited[node.getId()] ){

            //set the node to visited
            visited[node.getId()] = true;
            //print the node
            System.out.print(node.getId() + ") " + node.getName() + " Follows: ");
            //print the connections nodes
            for(Edge_M edge_print: node.getEdges()) System.out.print(edge_print.getFollowing().getName() + " ");
            System.out.print("\n");
            //for each relation we check if it has been visited, and we call recursion
            for(Edge_M edge :node.getEdges() ){
                if(!visited[edge.getFollowing().getId()]){
                    DFS(edge.getFollowing() );
                }
            }
        }
    }

    public static void DFS_notConnected(){
        for (Map.Entry<String, Node_M> entry : listNodes.entrySet()){
            if(!visited[entry.getValue().getId()]) {
                System.out.println("\nNew Circle found:");
                DFS(entry.getValue());
            }
        }
    }
    public static void printNode(Node_M node){
        //print the node
        System.out.print(node.getId() + ") " + node.getName() + " Follows: ");
        //print the connections nodes
        for(Edge_M edge_print: node.getEdges()) System.out.print(edge_print.getFollowing().getName() + " ");
        System.out.print("\n");

    }

    //BFS algorithm------------------------------------------------------------------------------------------------------

    void BFS(int s) {

        boolean visited[] = new boolean[];

        LinkedList<Integer> queue = new LinkedList();

        visited[s] = true;
        queue.add(s);

        while (queue.size() != 0) {
            s = queue.poll();
            System.out.print(s + " ");

            Iterator<Integer> i = adj[s].listIterator();
            while (i.hasNext()) {
                int n = i.next();
                if (!visited[n]) {
                    visited[n] = true;
                    queue.add(n);
                }
            }
        }
    }

    public static void showMostFollow(){

    }

    public static void main(String[] args) throws IOException {

        //variables
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int main_menu_option = 0;
        char followers_menu_option = 'p';
        char feed_menu_option = 'p';



        //read values from the text file
        try {
            BufferedReader in = new BufferedReader( new FileReader("C:\\Users\\marce\\Desktop\\"+ FILE_NAME +".txt"));

            //we define a variable to store the info of a user all in the same String
            String str;
            int numUsers = 0;

            //read the number of users and pass to "int"
            String index_loop = in.readLine();

            numUsers = Integer.parseInt(index_loop);

            //We want to improve the visited list-------------------------------------------------to dont use that many space
            visited = new boolean[10000];
            Arrays.fill(visited, Boolean.FALSE);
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



            }

            //lets read the interations now -------------------------------------------------------------------------------------------

            index_loop = in.readLine();

            numUsers = Integer.parseInt(index_loop);
                //System.out.println(numUsers);
            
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
        Scanner scanner = new Scanner(System.in);


        do {
            printMainMenu();
            main_menu_option = Integer.parseInt(reader.readLine());
            switch (main_menu_option) {
                case 1:
                    do {
                        printFollowersMenu();
                        followers_menu_option = scanner.next().charAt(0);
                        switch (followers_menu_option) {
                            case 'A':
                                System.out.println("\tThe user who follows the most accounts is:");
                                showMostFollow();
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
                    }while (followers_menu_option != 'E');

                    break;
                case 2:
                    do {
                        printFeedMenu();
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

