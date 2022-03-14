import org.w3c.dom.Node;
import org.w3c.dom.NodeList;

import java.io.IOException;
import java.util.*;

public class Graph {

    //declaration of the array visites and the list of nodes
    private boolean[] visited;
    private Node_M[] listNodes;
    private recommendUsers[] recommedList;
    private int maximun;

    //constructor of the graph
    public Graph(int total_users) {
        this.maximun = (total_users * 4) ;

        //inside the graph set the visited to FALSE
        this.visited = new boolean[maximun];
        Arrays.fill(visited, Boolean.FALSE);

        //initilizate the rec0mmend list
        this.recommedList = new recommendUsers[maximun];
        for(int e = 1; e < maximun; e++) {
            this.recommedList[e] = new recommendUsers();
        }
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

    //Recommend users algorithm - -- - --- -- -- - - - - - - - - - - - - - - - - - - -
    public void recommendUsersFiller(int id, int num_of_recommends){

        Node_M mainNode = listNodes[id];
        Node_M []finalNodes = new Node_M[num_of_recommends];
        //for(int w = 0; w < num_of_recommends; w++){
        //    finalNodes[w] = new Node_M();
        //}
        //1rst part - - - We get all the info needed, and we set up a punctuation
        for(Node_M node : listNodes){

            // 1) check if the user is being followed by actual user
            if(node != null) {

                for(Edge_M single_edge : mainNode.getEdges() ){
                    if(single_edge.getFollowing() == node){
                        recommedList[node.getId()].setFollowed();

                    }
                }

                // 2) check if the users that the main User follows him
                for (Edge_M edge : mainNode.getEdges()) {
                    for (Edge_M edge_2 : edge.getFollowing().getEdges()) {
                        if (edge_2.getFollowing() == node) {
                            recommedList[node.getId()].newFollowedByFollowing(edge_2.getFollowing());

                        }
                    }
                }
                // 3) check if the user has same interests as the mainUser
                for (String interest : mainNode.getInterests()) {
                    for (String interest_2 : node.getInterests()) {

                        if (Objects.equals(interest, interest_2)) {

                            recommedList[node.getId()].addSimilarInterest(interest_2);

                        }
                    }
                }
            }
        }


        //2nd part - - - We get the N mos relevant users
        for(int i = 1; i < maximun; i++){
            if(listNodes[i] != null) {

            }
        }
        //3nd part - - - We print the revelant users

        for(int i = 1; i < maximun; i++){
            if(listNodes[i] != null) {
                DIY_printer.printRecommendedUser(listNodes[i], recommedList[i] );
            }
        }




    }


}
