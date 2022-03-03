import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;

public class DFS {

    //declaration of the array and hashmap
    public static boolean[] visited;

    public static Map<String, Node_M> listNodes = new HashMap<>();

    //constructor
    public DFS(Map<String, Node_M> listNodes) {
        this.visited =  new boolean[10000];
        Arrays.fill(visited, Boolean.FALSE);

        this.listNodes = listNodes;

    }

    public static void DFS(Node_M node) {
        //set the Node to visited using the id of itself in the array Visited
        if(visited[node.getId()] == true){

        }else{
            //set the node to visited
            visited[node.getId()] = true;
            //print the node
            System.out.print(node.getId() + ") " + node.getName() + " Follows: ");
            //print the connections nodes
            for(Edge_M edge_print: node.getEdges()) System.out.print(edge_print.getFollowing().getName() + " ");
            System.out.print("\n");
            //for each relation we check if it has been visited, and we call recursion
            for(Edge_M edge :node.getEdges() ){
                if(visited[edge.getFollowing().getId()] == true){

                }else{
                    DFS(edge.getFollowing() );
                }
            }
        }
    }

    public static void DFS_notConnected(){

        for (Map.Entry<String, Node_M> entry : listNodes.entrySet()){
            if(visited[entry.getValue().getId()] == false) {
                System.out.println("\nNew Circle found:");
                DFS(entry.getValue());
            }
        }
    }


}
