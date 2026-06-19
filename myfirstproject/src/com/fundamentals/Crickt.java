package com.fundamentals;

public class Crickt {
	static int countryid= 11;
	static String countryname= "india";
	String cricktername;
	static {
		System.out.println("Welocme to india team");
		
	}

	public static void main(String[] args) {
		Crickt c1 = new Crickt();
		c1.cricktername="msd";
		System.out.println("good moring");
		System.out.println(countryid);// 0 --> 91
		System.out.println(countryname);// null --> India
		System.out.println(Crickt.countryid);
		System.out.println(Crickt.countryname);
		System.out.println(c1.cricktername);

		
	}

}
