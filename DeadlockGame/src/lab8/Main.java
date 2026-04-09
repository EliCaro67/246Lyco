package lab8; 




import java.util.StringJoiner;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("Players James and Mark have begun to exchange items.");
        Player james = new Player("James");
        james.placeItemInInventory("Hershey's Chocolate Bar");
        james.placeItemInInventory("Thin Mints");

        Player mark = new Player("Mark");
        mark.placeItemInInventory("Candy Corn");
        mark.placeItemInInventory("M&M's");

        Thread jamesGivesToMark = new Thread(new ExchangeItemsThread(mark, james, "Hershey's Chocolate Bar"));
        jamesGivesToMark.setName("jamesGivesToMark");

        Thread markGivesToJames = new Thread(new ExchangeItemsThread(james, mark, "Candy Corn"));
        markGivesToJames.setName("markGivesToJames");

        jamesGivesToMark.start();
        markGivesToJames.start();

        GameUtilities.sleepGameThread(1000);
        jamesGivesToMark.join();
        markGivesToJames.join();

        System.out.println("Mark now has these items in his inventory: " + mark.displayInventory());
        System.out.println("James now has these items in his inventory: " + james.displayInventory());

        GameUtilities.sleepGameThread(10000);

        System.out.println();

        int[] battleSimulationResults = new int[3];

        System.out.println("Player James has begun battle simulations!");
        for(int index = 0; index < battleSimulationResults.length; index++) {
            GameUtilities.runBattleSimulationForPlayer(james, 10, 10);
            battleSimulationResults[index] = james.getHitPoints();
            james.fullRecovery();
        }

        StringJoiner stringJoiner = new StringJoiner("\n", "**************\n","\n**************");
        stringJoiner.add("The results for James are as follows: ");

        for(int index = 0; index < battleSimulationResults.length; index++) {
            stringJoiner.add("Simulation " + index + ": " + battleSimulationResults[index]);
        }

        battleSimulationResults = new int[3];
        stringJoiner.add("");

        System.out.println("Player Mark has begun battle simulations!");
        for(int index = 0; index < battleSimulationResults.length; index++) {
            GameUtilities.runBattleSimulationForPlayer(mark, 10, 5);
            battleSimulationResults[index] = mark.getHitPoints();
            mark.fullRecovery();
        }

        stringJoiner.add("The results for Mark are as follows: ");

        for(int index = 0; index < battleSimulationResults.length; index++) {
            stringJoiner.add("Simulation " + index + ": " + battleSimulationResults[index]);
        }

        System.out.println(stringJoiner);
    }
}