package lottery; 

import java.net.*;
import java.io.*;
import java.util.Scanner;
public class CarothersLotteryClient { 
	
	public static void main(String[] args) {
		Scanner key = new Scanner(System.in); 
		int num1, num2, num3, num4, num5;
		System.out.println("Select 5 numbers between 1 and 59 for the Lottery.");  
		num1 = key.nextInt(); 
		num2 = key.nextInt(); 
		num3 = key.nextInt(); 
		num4 = key.nextInt();
		num5 = key.nextInt(); 
		sendNumbers(num1,num2,num3,num4,num5);
		
		
		try {
		
			Socket sock = new Socket("127.0.0.1",6013);
			InputStream in = sock.getInputStream();
			BufferedReader bin = new BufferedReader(new InputStreamReader(in)); 
			PrintWriter pout = new PrintWriter(sock.getOutputStream(), true);
			
			
			String line;
			while ( (line = bin.readLine()) != null) 
				System.out.println(line);
			
			sock.close(); 
			
			
		}
		catch (IOException ioe) {
		System.err.println(ioe);
		}
	}

	private static void sendNumbers(int num1, int num2, int num3, int num4, int num5) {
		// TODO Auto-generated method stub
		
	}

}
