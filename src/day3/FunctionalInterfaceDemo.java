package day3;

public class FunctionalInterfaceDemo {

	public static void main(String[] args) {
		Animal lion=()->{
			System.out.println("Lion Eating");
		};
		
		Animal tiger=()->{
			System.out.println("Tiger Eating");
		};

		Animal horse=()->{
			System.out.println("Horse Eating");
		};
		
		lion.eat();
		tiger.eat();
		horse.eat();
		
		
		
		Greet g1=(name)->{
			System.out.println("Welcome to Pune, "+ name);
		};
		
		g1.wish("Virat");
		
		
		Greet g2=name->{
			System.out.println("Welcome to Mumbai, "+ name);
		};
		
		g2.wish("Rohit");
		
		
		Greet2 g3=(c,n)->{
			System.out.println(String.format("Welcome to %s, %s", c,n));
		};
		
		g3.wish("Chennai", "MSD");
		
		
		
		
		
		
		
		Animal a1=new Horse();  // P p = new C()
		a1.eat();
	}

}
