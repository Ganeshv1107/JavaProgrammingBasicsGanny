package Day15;

class Animal
{
	String color="white";
	
	void eat() {
		System.out.println("Eating bread");
	}
		
}

class Dog extends Animal
{
	String color="black";
	
	void displayColor()
	{
		System.out.println(super.color);
	}


void eat()
{
	super.eat();
	
}
}

public class super_Keyword {

	public static void main(String[] args) {
		Dog d = new Dog();
		d.displayColor();
		d.eat();

	}

}


