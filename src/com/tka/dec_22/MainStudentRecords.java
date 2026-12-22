package com.tka.dec_22;

public class MainStudentRecords {

	public static void main(String[] args) {
		
   StudentRecords s1=new StudentRecords();
   s1.accept(1, "Rahul Gandhi", 75.01f);
   StudentRecords s2=new StudentRecords();
   s2.accept(2, "Narendra Modi", 80.40f);
   StudentRecords s3=new StudentRecords();
   s3.accept(3, "Donald Trump", 40.42f);
   
   s1.greaterthan75();
   s2.greaterthan75();
   s3.greaterthan75();
   
   s1.display();
   s2.display();
   s3.display();
   
   
   
		
		

	}

}
