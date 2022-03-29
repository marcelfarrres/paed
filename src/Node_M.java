import java.util.ArrayList;
import java.util.List;

public class Node_M {
    private int id;
    private String name;
    private String alias;
    private String[] interest;
    private List<Edge_M> list_edges;

    public Node_M() {
    }

    public Node_M(int id, String name, String alias, String[] interest) {
        this.id = id;
        this.name = name;
        this.alias = alias;
        this.interest = interest;
        this.list_edges = new ArrayList<>();

    }

    //setter
    public void setNewEdge(Edge_M connection)
    {
        this.list_edges.add(connection);
    }

    public void setInterest(String aux, int index){
        this.interest[index] = aux;
    }

    //getter
    public int getId() { return id; }
    public String getName() { return name; }
    public String getAlias() { return alias; }
    public String[] getInterests() { return interest; }
    public String getOneInterest(int id_new) { return interest[id_new]; }
    public Edge_M getOneEdge(int id_new) { return list_edges.get(id_new); }
    public List<Edge_M> getEdges(){return list_edges;}
    public List<Node_M> getSuccessors(){
        List<Node_M> solution = new ArrayList<Node_M>();
        for(Edge_M edge : this.list_edges){
            solution.add(edge.getFollowing());
        }
        return solution;
    }
    public void printSuccessors(){

        for(Edge_M edge : this.list_edges){
            System.out.print(" " + edge.getFollowing().getId());
        }
        System.out.println();
    }

    //getter of the edges
    public String getNameEdge(int id_new){
        return list_edges.get(id_new).getFollowing().getName();
    }



}
