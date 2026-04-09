package lab8; 



public class GameUtilities {

    private GameUtilities() {}

    public static void sleepGameThread(int waitTime) {
        try {
            Thread.sleep(waitTime);
        } catch (InterruptedException e) {
            System.out.printf("%s: Following error was thrown: %s\n",
                    Thread.currentThread().getName(), e.getMessage());
        }
    }

    public static void runBattleSimulationForPlayer(Player player, int combatTurns,
                                                    int potions) {

        for (int i = 0; i < potions; i++) {
            player.placeItemInInventory("Health Potion");
        }

        Thread[] battleSimulationThreads = new Thread[combatTurns];

        System.out.println("Simulating combat....");
        for (int i = 0; i < combatTurns; i++) {
            Thread battleSimulationThread = new Thread(new BattleSimulationThread(player));
            battleSimulationThread.setName("battleSimulationThread" + i);
            battleSimulationThreads[i] = battleSimulationThread;
        }

        for (Thread battleSimulationThread : battleSimulationThreads) {
            battleSimulationThread.start();
        }

        sleepGameThread(1000);

        for (Thread battleSimulationThread : battleSimulationThreads) {
            try {
                battleSimulationThread.join();
            } catch (InterruptedException e) {
                System.out.printf("%s: Following error was thrown: %s\n",
                        Thread.currentThread().getName(), e.getMessage());
            }
        }

        System.out.println("Simulation complete!");
    }
}