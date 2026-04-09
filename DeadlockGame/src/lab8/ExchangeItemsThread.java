package lab8;


public class ExchangeItemsThread implements Runnable {
    private final Player player1;
    private final Player player2;
    private final String item;

    public ExchangeItemsThread(Player player1, Player player2, String item){

        this.player1 = player1;
        this.player2 = player2;
        this.item = item;

    }

    @Override
    public void run() {
        player1.takeItemFromPlayer(item, player2);
    }
}
