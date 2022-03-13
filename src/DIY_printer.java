public class DIY_printer {

    public DIY_printer() {

    }
    public static void printMainMenu(){
        System.out.print(".* LinkedTree *.");
        System.out.println(" ");
        System.out.println("1. Followers (Graphs)");
        System.out.println("2.  Feed (Trees)");
        System.out.println("3. TO BE SPECIFIED");
        System.out.println("4. TO BE SPECIFIED");
        System.out.println(" ");
        System.out.println("5. Exit");
        System.out.println(" ");
        System.out.print("Choose an option: ");


    }

    public static void printFollowersMenu(){
        System.out.println("\tA. Explore the network");
        System.out.println("\tB. Suggest users");
        System.out.println("\tC. Contextualize drama");
        System.out.println("\tD. Networking\n");
        System.out.println("\tE. Go back\n");
        System.out.print("\tWhat functionality do you want to run? ");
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

    public static void printGraph(Graph graph){
        for(Node_M sn : graph.getListNodes()) {
            if(sn != null) {
                System.out.print(sn.getId() + ", " + sn.getName() + ", " + sn.getAlias());
                for (String interest : sn.getInterests()) System.out.print(", " + interest);
                System.out.print("\n    Following:");
                for (Edge_M interaction : sn.getEdges()) System.out.print(" " + interaction.getFollowing().getName());
                System.out.println("\n");
            }

        }
    }

    public static void printNode(Node_M node){

        System.out.println("    " + node.getId() + " - " + node.getName() + " (" + node.getAlias() + ")" );
        System.out.print("    Interests: ");
        for(String interest: node.getInterests()) System.out.print(" -" + interest);
        System.out.println(" ");


    }
}
