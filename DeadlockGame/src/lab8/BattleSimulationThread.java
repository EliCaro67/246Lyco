package lab8;

public class BattleSimulationThread implements Runnable {
    private final Player player;

    public BattleSimulationThread(Player player) {
        this.player = player;
    }

    @Override
    public void run() {
        player.takeDamage();
        player.usePotion();
    }
}
