import java.util.*;

public class Graph {

    //declaration of the array and hashmap
    private boolean[] visited;
    private Node_M[] listNodes;

    //constructor of the graph
    public Graph(int total_users) {
        int maximun = (total_users * 3) + 1;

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
    /*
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
    */
}
