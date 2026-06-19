package com.fundamentals;

public class Employe {
	// Instances variable;
	int  Emp_id;
	String Emp_name;
	int  Emp_salary;
	
	// static variable 
	
	static String  Emp_dept = "cse";
	
	

	public static void main(String[] args) {
		System.out.println(Emp_dept);
		Employe E1 = new Employe();
		E1.Emp_id = 11;
	    E1.Emp_name ="Abhi";
	    E1.Emp_salary= 20000;
   System.out.println(E1.Emp_id);
   System.out.println(E1.Emp_name);
   System.out.println(E1.Emp_salary);
   
  
   Employe E2 = new Employe();
	E2.Emp_id = 12;
   E2.Emp_name ="mani";
   E2.Emp_salary= 30000;
   System.out.println(E2.Emp_id);
   System.out.println(E2.Emp_name);
   System.out.println(E2.Emp_salary);
    
   Employe E3 = new Employe();
	E2.Emp_id = 12;
  E2.Emp_name ="mani";
  E2.Emp_salary= 30000;
  System.out.println(E2.Emp_id);
  System.out.println(E2.Emp_name);
  System.out.println(E2.Emp_salary);

   
	}

}
