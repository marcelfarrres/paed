package Tree_Folder;

public class DIY_printer_tree {

    public DIY_printer_tree() {
    }

    public static void printFeedMenu(){
        System.out.println("\tA. Add algorithm");
        System.out.println("\tB. Remove algorithm");
        System.out.println("\tC. List algorithms");
        System.out.println("\tD. Search by timestamp (exact)");
        System.out.println("\tE. Search by timestamp (range)\n");
        System.out.println("\tF. Go back\n");
        System.out.print("\tWhat functionality do you want to run? ");
    }

    public static void printAddNodeAtTheTree(){
        System.out.println("\tEnter algorithm's: identifier, name, language, cost & timestamp (ALL SEPARATED BY 1 SPACE)");
    }
}
