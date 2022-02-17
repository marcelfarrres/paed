public class Node {
    private int id;
    private String name;
    private String alias;
    private String[] interest;
    private Edge[] connections;

    public Node() {
    }

    public Node(int id, String name, String alias, String[] interest) {
        this.id = id;
        this.name = name;
        this.alias = alias;
        this.interest = interest;
    }

    // standard getters and setters
}
