package Tree_Folder;

import java.time.Instant;

public class DIY_printer_tree {

    public DIY_printer_tree() {
    }

    public static void printFeedMenu(){
        System.out.println("\tA. Add algorithm");
        System.out.println("\tB. Remove algorithm");
        System.out.println("\tC. List algorithms");
        System.out.println("\tD. Search by timestamp (exact)");
        System.out.println("\tE. Search by timestamp (range)\n");
        System.out.println("\tF. [AVL] Add algorithm");
        System.out.println("\tG. [AVL] Remove algorithm");
        System.out.println("\tH. [AVL] List algorithms");
        System.out.println("\tY. [AVL] Search by timestamp (exact)");
        System.out.println("\tJ. [AVL] Search by timestamp (range)\n");
        System.out.println("\tK. Go back\n");
        System.out.print("\tWhat functionality do you want to run? ");
    }

    public static void printAddNodeAtTheTree(){
        System.out.println("\tEnter algorithm's: identifier, name, language, cost & timestamp (ALL SEPARATED BY 1 SPACE)");
    }

    public static void printNodeTime(Node_T node){
        Instant instant = Instant.ofEpochSecond(node.timestamp);
        System.out.println(node.id + ") " + node.name + ": " + node.language + ", " + node.cost + ": " + instant);
    }

}
