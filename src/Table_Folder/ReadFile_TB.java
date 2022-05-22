package Table_Folder;

import Graph_Folder.Graph;
import Graph_Folder.Node_G;

import java.io.BufferedReader;
import java.io.IOException;

public class ReadFile_TB {

    private int counter;

    private Table table;


    //constructor + read the file
    public ReadFile_TB(String Filename) throws IOException {

        counter = 0;
        //read values from the text file
        BufferedReader in = new BufferedReader( new java.io.FileReader("C:\\Users\\marce\\Desktop\\PAED_2ndSem\\TextFiles\\tables\\"+ Filename +".txt"));

        //we define a variable to store the info of a user all in the same String
        String str;
        int numBusiness = 0;

        //read the number of users and pass to "int"
        String index_loop = in.readLine();
        numBusiness = Integer.parseInt(index_loop);


        //we define an array of strings to store the all the user info provided
        //uis = User Info Separated
        String[] uis;

        table = new Table(numBusiness);

        for (int i = 0; i < numBusiness - 1; i++) {

            //we scan a user and all his info separated by ";"
            str = in.readLine();
            //uis = User Info Separated
            uis = str.split(";");

            //insert
            table.addBusiness(uis[0], uis[1], Integer.parseInt(uis[2]));
            counter++;
        }
        System.out.println("COUNTER TABLES: " + counter);
        in.close();
    }

    public Table getTable() {
        return table;
    }
}

