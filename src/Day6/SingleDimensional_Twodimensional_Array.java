package Day6;

public class SingleDimensional_Twodimensional_Array {

	public static void main(String[] args) {
		//Single dimensional array
		
		//1)Declare and array
		       
		          //approach 1
		              int a[]= new int [4];
		          //approach 2
		              int b[]= {10,20,30,40,50};
		              
		              //add values into array
		              
		              a[0] =100;
		              a[1]=200;
		              a[2] =300;
		              a[3] =400;
		              
		   System.out.println("Value of the first element of a: " +a[0]);
		   System.out.println(b[2]);
		   
		   //size of array
		   System.out.println(b.length);
		   
		   //Read multiple values from an array - using for loop to get that 
		   
		   //normal for loop
		   
		   for(int i=0 ;i<=4;i++)
		   {
			   System.out.println("array values of b are : "+b[i]);
		   }
		   
		   //enhanced for loop
		   
		   for(int res:a)
		   {
			   System.out.println(res);
		   }
		   
		   
		   //Two dimensional array
		   
		   int c[][] = new int[2][2]; //approach 1
		   int d[][ ]= {{70,90},{120,150}};
		   
		   //size of two dimensional array
		   
		   System.out.println(d[1].length);
		   
		   
		             

	}

}
