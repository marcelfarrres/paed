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

    //setter
    public void setFollowing(Node_M aux){
        this.following = aux;
    }

    public void setInteractions(int interactions) {
        this.interactions = interactions;
    }

    public void setTimestamp(int timestamp) {
        this.timestamp = timestamp;
    }

    //getter

    public int getInteractions() {
        return interactions;
    }

    public int getTimestamp() {
        return timestamp;
    }

    public Node_M getFollowing() {
        return following;
    }
}
