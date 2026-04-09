package lottery;
import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;
import java.io.*;
import java.net.Socket;

public class CarothersLotteryClient {
	 private static final Scanner keyboard = new Scanner(System.in);

	    public static void main(String[] args) {
	        try (Socket socket = new Socket("localhost", 6013);
	             PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
	             BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()))) {

	            Set<Integer> input = getPlayerNumbers();
	            out.println(String.join(",", input.stream().map(String::valueOf).toArray(String[]::new)));

	            String response = in.readLine();
	            System.out.println("You won: $" + response);
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }

	    static Set<Integer> getPlayerNumbers() {
	        Set<Integer> numbers = new HashSet<>();
	        while (numbers.size() < 5) {
	            System.out.print("Enter integer " + (numbers.size() + 1) + " (1-59): ");
	            try {
	                int num = Integer.parseInt(keyboard.nextLine());
	                if (num < 1 || num > 59) {
	                    System.out.println("Number must be between 1 and 59.");
	                } else if (!numbers.add(num)) {
	                    System.out.println("Duplicate number. Please enter a different number.");
	                }
	            } catch (NumberFormatException e) {
	                System.out.println("Invalid input. Please enter an integer.");
	            }
	        }
	        return numbers;
	    }
	}