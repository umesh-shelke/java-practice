package com.tka.dec_01;

public class ProfitLoss {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		int cp = 10;
		int sp = 10;

		if (sp > cp) {
			int profit = sp - cp;
			System.out.println("Profit Rs : " + profit);
		}

		else if (cp > sp) {
			int loss = cp - sp;
			System.out.println("Loss Rs : " + loss);
		}

		else {
			System.out.println("No Profit No Loss");
		}

	}

}
