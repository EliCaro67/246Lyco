package lottery; 

import java.net.*;
import java.io.*;
import java.util.Arrays;
import java.util.Random;
import java.util.Random.*;
import java.util.Set;

public class CarothersLotteryServer {  
	private static int jackpot = 100; 
	private static final int highest_num = 59; 
	private static final int input = 5; 
	
	public static void main(String[] args) {
		Random rand = new Random(); 
		int[] jackpot_nums = new int[5];
		
		for(int i = 0; i < 5; i++) {  
			jackpot_nums[i] = rand.nextInt(highest_num + 1);
			
		}
		
		System.out.println("The Jackpot numbers are: " + Arrays.toString(jackpot_nums));
		
		try(ServerSocket sock = new ServerSocket(6013)) {
			
			while (true) {
			Socket client = sock.accept();
			PrintWriter pout = new PrintWriter(client.getOutputStream(), true); 
			InputStream in = client.getInputStream();
			BufferedReader bin = new BufferedReader(new InputStreamReader(in));
			
			 String line = bin.readLine();
	            
			
			
			
			pout.println(new java.util.Date().toString()); 
			
			
			
			client.close();
			}
		}
		catch (IOException ioe) {
		System.err.println(ioe);
		}
	}

}
