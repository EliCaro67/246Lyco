package lottery; 
import java.io.*;
import java.net.*;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Random;
import java.util.Set;

public class CarothersLotteryServer {
    private static final int PORT = 6013;
    private static int JACKPOT = 100;
    private static final int MAX = 59;

    public static void main(String[] args) {
        try {
            Random rand = new Random();
            int[] jackpotNumbers = new int[5];
            for (int i = 0; i < 5; i++) {
                jackpotNumbers[i] = rand.nextInt(MAX) + 1; 
            }
            System.out.println("Jackpot Numbers: " + Arrays.toString(jackpotNumbers));

            ServerSocket serverSocket = new ServerSocket(PORT);
            System.out.println("Connect to Server");

            while (true) {
                try (Socket clientSocket = serverSocket.accept()) {
                    System.out.println("Client is Connected to Server");
                    handleClient(clientSocket, jackpotNumbers);
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void handleClient(Socket clientSocket, int[] jackpotNumbers) {
        try (BufferedReader in = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
             PrintWriter out = new PrintWriter(clientSocket.getOutputStream(), true)) {

            String inputLine = in.readLine();
            Set<Integer> playerNumbers = parseInput(inputLine);
            System.out.println("Received numbers: " + playerNumbers);

            int winAmount = checkForWin(playerNumbers, jackpotNumbers);
            out.println(winAmount);
            updateJackpot(winAmount);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static Set<Integer> parseInput(String inputLine) {
        Set<Integer> numbers = new HashSet<>();
        String[] tokens = inputLine.split(",");
        for (String token : tokens) {
            numbers.add(Integer.parseInt(token.trim()));
        }
        return numbers;
    }

    private static int checkForWin(Set<Integer> playerNumbers, int[] jackpotNumbers) {
        Set<Integer> winningNumbers = new HashSet<>();
        for (int num : jackpotNumbers) {
            winningNumbers.add(num);
        }
        return playerNumbers.equals(winningNumbers) ? JACKPOT : 0;
    }

    private static void updateJackpot(int winAmount) {
        if (winAmount > 0) {
            JACKPOT -= winAmount;
            System.out.println("Player has won! Updated jackpot: $" + JACKPOT);
        } else {
            JACKPOT += 5;  
            System.out.println("Player has lost. Updated jackpot: $" + JACKPOT);
        }
    }
}