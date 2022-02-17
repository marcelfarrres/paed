public class Edge {


    private Node following;
    private int timestamp;
    private int interactions;



    public Edge() {
    }

    public Edge(Node following, int timestamp, int interactions) {
        this.following = following;
        this.timestamp = timestamp;
        this.interactions = interactions;
    }

    // standard getters and setters
}
