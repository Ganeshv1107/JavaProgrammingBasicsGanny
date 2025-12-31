package Day12;

public class Constructor_Overloading_box {

	public static void main(String[] args) {
		
		box b= new box();
		
		System.out.println(b.volume());
		
		box r = new box(65,58,70);
		
		int vol = r.volume();
		
		System.out.println("volume of the box is: "+vol);
		
		box z= new box(10);
		
		System.out.println(z.volume());

	}

}
