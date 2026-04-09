package lab8; 




public class Player {
    private final String USERNAME;
    private final Inventory INVENTORY;

    private int hitPoints;

    public Player(String username){
        this.USERNAME = username;
        this.INVENTORY = new Inventory();
        this.hitPoints = 100;
    }

    public String getUsername() {
        return USERNAME;
    }

    public String displayInventory() {
        return INVENTORY.getItems();
    }

    public synchronized void takeItemFromPlayer(String item, Player otherPlayer) {
        System.out.printf("%s: Giving item %s from %s to %s!\n", Thread.currentThread().getName(), item, otherPlayer.getUsername(), this.getUsername());

        GameUtilities.sleepGameThread(1000);

        placeItemInInventory(otherPlayer.givePlayerItem(item));
    }

    public synchronized void placeItemInInventory(String item) {
        GameUtilities.sleepGameThread(1000);
        INVENTORY.insertItem(item);
        System.out.printf("%s: %s inventory added: %s\n", Thread.currentThread().getName(), this.getUsername(), item);
    }

    public String givePlayerItem(String item) {
        System.out.printf("%s: %s inventory removed: %s\n", Thread.currentThread().getName(), this.getUsername(), item);
        return INVENTORY.removeItem(item);
    }

    public void removeItemFromInventory(String item) {
        INVENTORY.removeItem(item);
    }

    public synchronized void takeDamage() {
        GameUtilities.sleepGameThread(10);

        hitPoints -= 5;
    }

    public synchronized void usePotion() {
        if (!INVENTORY.containsItem("Health Potion")) {
            return;
        }

        hitPoints += 5;

        try {
            removeItemFromInventory("Health Potion");
        } catch (IndexOutOfBoundsException indexOutOfBoundsException) {
            System.out.printf("Player %s is out of health potions!", getUsername());
        }
    }

    public synchronized int getHitPoints() {
        return hitPoints;
    }

    public int getMaxHitPoints() {
        return 100;
    }

    public void fullRecovery() {
        hitPoints = getMaxHitPoints();
    }
}
