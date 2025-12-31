package Java_programming_basics;

public class Operators_Java {

	public static void main(String[] args) {
		//arithmetic operator
		int a=20,b=10;
		int sum = a+b;
		System.out.println(sum);
		System.out.println((a-b));
		System.out.println((a*b));
		System.out.println((a/b));
		System.out.println((a%b));
		
		//Relational Operator
		System.out.println((a>b));
		System.out.println((a>=b));
		System.out.println((a<b));
		System.out.println((a<=b));
		System.out.println((a!=b));
		System.out.println((a==b));
		
		//logical operators -- it gives only results based on the boolean conditions like AND OR NOT
		System.out.println("The logical operator output is given below ");
		System.out.println((a>=b)&&(a<b));
		System.out.println((a!=b)||(a==b));
		
		//Increment and decrement operator
		
		System.out.println("Increment and decrement operator output");
		
		int d = 40,e=60;
		d++;
		System.out.println(d);
		e--;
		
		int result = d--;
		System.out.println(result);
		
		System.out.println(e);
		
		//Assignment Operator
		
		System.out.println("Assignment operator example");
		d+=6;
		System.out.println(d);
		e/=6;
		System.out.println(e);
		
		//conditional Operator
		
		int f = 200, h =100;
		
		int res =(f>h)?f:h;
		
		System.out.println("Conditional operator example");
		
		System.out.println(res);
		
		
		//example 2 for conditional
		
		int personAge=20;
		String vote = (personAge>=18)?"Eligible":"Not eligible";
		System.out.println(vote);
		
		//Example 3
		
//		int x=(2==2)? 100:200;
//		System.out.println(x);
		
				
		
		
		
		
		

	}

}
