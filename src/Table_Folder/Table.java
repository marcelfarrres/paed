package Table_Folder;

public class Table {

    private Node_TB[] nodes_list;
    private int num_users;

    public Table(int num_users) {
        this.nodes_list = new Node_TB[num_users];
        this.num_users = num_users ;
    }

    //Aclaration: the price is always 6 digit long, otherwise we should use a forloop using the number of digits
    private int getKey(String name){
        return ( % 100) + ((price % 10000)/100) + (price / 10000);
    }

    public void addNode(String name, String day, int price){
        Node_TB newNode = new Node_TB(name, day, price);
        int newKey = getKey(price);


    }
}
