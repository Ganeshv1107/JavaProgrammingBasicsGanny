package Day7;

public class Print_EvenAndOddNumbers {

	public static void main(String[] args) {
		
		int a[]= {10,15,13,16,18,19,21,23,25,28};
		
		for(int i=0;i<a.length;i++)
		{
			if(a[i]%2==0)
			{
				System.out.println("even numbers are: "+a[i]);
			}
			
			else 
			{
				System.out.println("Odd numbers are: "+a[i]);
			}
		}

	}

}
