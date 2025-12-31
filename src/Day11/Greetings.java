package Day11;

public class Greetings {
	
	//No params, no return value 
	
	void m1()
	{
		System.out.println("Hello how are you");
	}
	
	//No params, return values
	
	int m2()
	{
		return(20000);
	}
	
	//Take params, no return value
	
	void m3(char a)
	{
		System.out.println("Hello "+a);
	}
	
	//Take params, return values
	
	String m4(String x,String y)
	{
		return(x+"weds"+y);
	}

	public static void main(String[] args) {
	
		Greetings g= new Greetings();
		g.m1();
        int res = g.m2();
        System.out.println(res);
        g.m3('G');
        String wedd = g.m4("Ganesh", "Ramu");
        System.out.println(wedd);
	}

}
