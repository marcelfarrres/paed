public class Edge_M {


    private Node_M following;
    private int timestamp;
    private int interactions;



    public Edge_M() {
    }

    public Edge_M(Node_M following, int timestamp, int interactions) {
        this.following = following;
        this.timestamp = timestamp;
        this.interactions = interactions;
    }

    // standard getters and setters
}
