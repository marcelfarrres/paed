package Table_Folder;

import java.util.ArrayList;

public class Table {

    private ArrayList<Node_TB>[] nodes_list;
    private int num_users;

    public Table(int num_users) {
        int [] nodes = new int[20];
        nodes_list = new ArrayList[num_users ];
        for(int i = 0; i < num_users; i++) {
            this.nodes_list[i] = new ArrayList <Node_TB>();
        }
        this.num_users = num_users ;
    }

    public void addBusiness(String name, String day, int price){
        Business newBusiness = new Business(name, day, price);
        int key = getKey(name);
        addNode(newBusiness, key);
    }

    private void addNode(Business business, int key){


        if(key < num_users){
            System.out.println(business.name + " with the key: " + key);
            this.nodes_list[key - 1].add(new Node_TB(business, key));
        }else{
            System.out.print(key + "/2 = " + key/2 + "-> " );
            addNode(business, key/2);
        }



    }

    private int getKey(String name) {
        int hash = 0;
        for (int i = 0; i < name.length(); i++) {
            hash += (name.charAt(i) * i);
        }
        return hash % this.num_users;
    }


}
