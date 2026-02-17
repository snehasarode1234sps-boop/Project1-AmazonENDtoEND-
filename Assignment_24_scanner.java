package Java_Assignment;

import java.util.Scanner;

public class Assignment_24_scanner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
         Scanner s=new Scanner(System.in);
         System.out.println("Enter value1");
         double value1=s.nextDouble();
         System.out.println("Enter value2");
         double value2=s.nextDouble();
         double add= value1+value2;
         System.out.println("Addition of value1 & value2  =" +add);
         double sub= value1-value2;
         System.out.println("Subtraction of value3 & value4  =" +sub);
         double div= value1/value2;
         System.out.println("division of value1 & value2  =" +div);
         double mul= value1*value2;
         System.out.println("Multiplication of value1 & value2  =" +mul);
         double mod= value1%value2;
         System.out.println("Multiplication of value1 & value2  =" +mod);
         
         s.close();
	}
	
}	
		        
		     
		
	
	


