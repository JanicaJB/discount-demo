package com.demo.java;
import java.io.*;

 public class Discount {
	 public static void main(String args[]) throws IOException {
	        int dis, bill, x;
	        BufferedReader br = new BufferedReader(new InputStreamReader(System.in));
	        System.out.print("Enter bill amount: ");
	        int amount = Integer.parseInt(br.readLine());
	 }
	   public int discount(int bill) {
	        if (bill > 5000) {
	            int x = (bill / 100) * 10; 
	            return bill - x;
	        } else if (bill >= 2000 && bill <= 5000) {
	            int x = (bill / 100) * 5; 
	            return bill - x;
	        } else {
	            return bill; 
	        }
	 }
}
	       
 

  