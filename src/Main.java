import java.io.*;
import java.util.*;


public class Main  {

    //constant filename
    public static final String FILE_NAME = "FileM";



    public static void showMostFollow(){

    }

    public static void main(String[] args) throws IOException {

        //variables
        BufferedReader reader = new BufferedReader(new InputStreamReader(System.in));
        int main_menu_option = 0;
        char followers_menu_option = 'p';
        char feed_menu_option = 'p';

        //initializate the graph
        ReadFile_M readf = new ReadFile_M(FILE_NAME);
        Graph graph = readf.getGraph();


        System.out.println();
        Scanner scanner = new Scanner(System.in);

        graph.recommendUsersFiller(1, 3);
        do {
            DIY_printer.printMainMenu();
            main_menu_option = Integer.parseInt(reader.readLine());
            switch (main_menu_option) {
                case 1:
                    do {
                        DIY_printer.printFollowersMenu();
                        followers_menu_option = scanner.next().charAt(0);
                        switch (followers_menu_option) {
                            case 'A':
                                System.out.println("\n\tThe user who follows the most accounts is:\n");
                                DIY_printer.printNode(graph.getOneNode(1));
                                System.out.println("");
                                graph.BFS_notConnected(graph.getOneNode(1));
                                break;
                            case 'B':
                                System.out.print("\nEnter your identifier: ");
                                graph.recommendUsersFiller(Character.getNumericValue(scanner.next().charAt(0)), 3);

                                break;
                            case 'C':
                                //code
                                break;
                            case 'D':
                                //code
                                break;

                        }
                    }while (followers_menu_option != 'E');

                    break;
                case 2:
                    do {
                        DIY_printer.printFeedMenu();
                        feed_menu_option = scanner.next().charAt(0);
                        switch (followers_menu_option) {
                            case 'A':

                                break;
                            case 'B':
                                //code
                                break;
                            case 'C':
                                //code
                                break;
                            case 'D':
                                //code
                                break;
                            case 'E':
                                break;

                        }
                    }while (feed_menu_option != 'F');
                    break;
                case 3:
                    //code
                    break;
                case 4:
                    //code
                    break;


            }

        }while(main_menu_option != 5);
    }

}

