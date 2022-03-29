import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import java.io.IOException;
import java.util.*;

public class Graph {

    //declaration of the array visites and the list of nodes
    private boolean[] visited;
    private Node_M[] listNodes;

    private int maximun;

    //declaration of the stack that will be used in the drama option
    Stack<Node_M> stack = new Stack<Node_M>();

    //constructor of the graph
    public Graph(int total_users) {
        this.maximun = (total_users * 4) ;

        //inside the graph set the visited to FALSE
        this.visited = new boolean[maximun];
        Arrays.fill(visited, Boolean.FALSE);


        //initialize the list of nodes
        this.listNodes =new Node_M[maximun];

    }

    //insert a node function
    public void putNode(int id, String name, String alias, String[] interest){
        Node_M node = new Node_M(id, name, alias, interest);
        this.listNodes[id] = node;
    }

    //insert an edge function
    public void putEdge(int id, Node_M following, int timestamp, int interactions){
        this.listNodes[id].setNewEdge(new Edge_M(following, timestamp, interactions));
    }

    //get a node
    public Node_M[] getListNodes() {
        return listNodes;
    }

    public Node_M getOneNode(int id){
        return listNodes[id];
    }

    //DFS algorithms---------------------------------------------------------------------------------------------------------
    public void DFS(Node_M node) {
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

    public void DFS_notConnected(){
        for (Node_M node : listNodes){
            if(node != null) {
                if (!visited[node.getId()]) {
                    System.out.println("\nNew Circle found:");
                    DFS(node);
                }
            }
        }
        //set to false the visited list
        Arrays.fill(visited, Boolean.FALSE);
    }


    //BFS algorithm------------------------------------------------------------------------------------------------------
    void BFS(Node_M node) {
        //create a linkedlist in order to store the nodes that will be analyzed in the future
        LinkedList<Node_M> queue = new LinkedList();
        queue.add(node);
        visited[node.getId()] = true;

        //while there are nodes inside the linkedlist..
        while(queue.size() != 0){
            //print the first element in the queue
            if(visited[queue.getFirst().getId()] ) {
                System.out.println("Here are their followed accounts:\n");
            }
            //for each edge that the first node in the queue has, we will store the connections in the queue
            for(Edge_M edge: queue.poll().getEdges()){

                if(!visited[edge.getFollowing().getId()]){

                    DIY_printer.printNode(edge.getFollowing());
                    System.out.print("\n");
                    visited[edge.getFollowing().getId()] = true;
                    queue.add(edge.getFollowing());
                }

            }
        }
    }

    public void BFS_notConnected(Node_M firstNode){
        BFS(firstNode);

        for (Node_M node : listNodes){
            if(node != null) {
                if (!visited[node.getId()]) {
                    System.out.println("\n - - - - - New Circle found: - - - - - ");
                    BFS(node);
                }
            }
        }
        //set to false the visited list
        Arrays.fill(visited, Boolean.FALSE);
    }

    //Recommend users algorithm -------------------------------------------------------------------------------------------
    public void recommendUsersFiller(int id, int num_of_recommends){

        //define the variables and arrays
        recommendUsers[] recommedList;
        //initialize the rec0mend list
        recommedList = new recommendUsers[maximun];
        for(int e = 1; e < maximun; e++) {
            recommedList[e] = new recommendUsers();
        }

        System.out.println("id: " +id + "\n");
        Node_M mainNode = listNodes[id];

        int counter_final = 0;
        int bigPunt = 0;
        int []savePunt = new int[num_of_recommends];
        Node_M []finalNodes = new Node_M[num_of_recommends];

        //we set the node that the ask for recommends with a negative punctuation
        recommedList[id].addPunctuation(-10000000);


        //1rst part - - - We get all the info needed, and we set up a punctuation
        for(Node_M node : listNodes){
            if(node != null) {

                // 1) check if the user is being followed by actual user
                for(Edge_M single_edge : mainNode.getEdges() ){
                    if(single_edge.getFollowing() == node){
                        recommedList[node.getId()].setFollowed();
                        //add to the punctuation
                        recommedList[node.getId()].addPunctuation(-10000000);
                    }
                }

                // 2) check if the users that the main User follows him
                for (Edge_M edge : mainNode.getEdges()) {
                    for (Edge_M edge_2 : edge.getFollowing().getEdges()) {
                        if (edge_2.getFollowing() == node) {
                            recommedList[node.getId()].newFollowedByFollowing(edge.getFollowing());
                            //add to the punctuation
                            recommedList[node.getId()].addPunctuation(1);
                        }
                    }
                }

                // 3) check if the user has same interests as the mainUser
                for (String interest : mainNode.getInterests()) {
                    for (String interest_2 : node.getInterests()) {
                        if (Objects.equals(interest, interest_2)) {
                            recommedList[node.getId()].addSimilarInterest(interest_2);
                            //add to the punctuation
                            recommedList[node.getId()].addPunctuation(4);
                        }
                    }
                }

                // 4) check if the user is following the main user
                for(Edge_M following: node.getEdges()){
                    if(following.getFollowing() == mainNode){
                        recommedList[node.getId()].setFollowback();
                        //add to the punctuation
                        recommedList[node.getId()].addPunctuation(7);
                    }
                }

            }
        }



        //2nd part - - - We find the N most similar to the user

        for(int e = 0; e < num_of_recommends; e++){
            bigPunt = 0;

            for(int q = 0; q < maximun; q++){
                if (listNodes[q] != null) {
                    if(recommedList[q].getPunctuation() > bigPunt) {
                        bigPunt = recommedList[q].getPunctuation();
                        finalNodes[e] = listNodes[q];
                    }
                }
            }
            savePunt[e] = recommedList[finalNodes[e].getId()].getPunctuation();
            recommedList[finalNodes[e].getId()].addPunctuation(-1000000);
        }

        //3rd part - - - print the recommended users
        for(int i = 0; i < num_of_recommends; i++){
            //assign the recommended user that we will work with to make it easier
            recommendUsers final_rec = recommedList[finalNodes[i].getId()];
            //return their real punt
            recommedList[finalNodes[i].getId()].setPunctuation(savePunt[i]);
            DIY_printer.printNode(finalNodes[i]);
            //print the last phrase
            counter_final = 0;
            System.out.print("\tCriteria: ");

            if(final_rec.getFolloback() ) {
                System.out.print("They follow you");
                counter_final++;
            }
            if (final_rec.getNum_similarInterests() > 0) {
                if(counter_final > 0){
                    System.out.print(", you share " + final_rec.getNum_similarInterests() + " interests");
                }else{
                    System.out.print("You share " + final_rec.getNum_similarInterests() + " interests");
                }
                counter_final++;
            }

            if (final_rec.getNum_followedByFollowing() > 0) {
                if (counter_final == 0) {
                    System.out.print("Is followed by ");
                } else {
                    System.out.print(" and is followed by ");
                }

                for (int t = 0; t < final_rec.getNum_followedByFollowing(); t++) {
                    System.out.print(final_rec.getFollowedByFollowing()[t].getId() + " - " + final_rec.getFollowedByFollowing()[t].getName() + " (" + final_rec.getFollowedByFollowing()[t].getAlias() + ")");
                    if (t + 1 < final_rec.getNum_followedByFollowing()) {
                        System.out.print(", ");
                    }
                }
            }

            System.out.println("");
            System.out.println("\tPunctuation: " + recommedList[finalNodes[i].getId()].getPunctuation()  + "\n");
        }
    }

    //contextualizing drama---------------------------------------------------------------------------------------------

    public void contDrama(Node_M MostFollowedNode){

        //if there are nodes without visiting
        for (Node_M node : listNodes){
            if(node != null) {
                if (!visited[node.getId()]) {
                    System.out.println("\n - - - - - New Circle found: - - - - - " + node.getId());
                    drama_visiter(node);
                }
            }
        }

        //print the stack
        while(!stack.empty()){
            Node_M aux = stack.pop();
            System.out.print(aux.getId() + " - " + aux.getName() + " (" + aux.getAlias() + ")");
            aux.printSuccessors();
            if(stack.size() != 0){
                System.out.println("↓");
            }
        }

        //set to false the visited list
        Arrays.fill(visited, Boolean.FALSE);
    }

    public void drama_visiter(Node_M node){
        for(Node_M successor : node.getSuccessors()){
            if(!visited[successor.getId()]){
                drama_visiter(successor);
            }
        }

        visited[node.getId()] = true;
        stack.add(node);

    }



}
