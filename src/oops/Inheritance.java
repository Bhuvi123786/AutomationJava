package oops;

class Animal{
	void Bark() {
		System.out.println("When Dog is Barking");
	}
}
class Pandu extends Animal{
	void run() {
		System.out.println("Pandu running away from the Dog");
	
    }
}

public class Inheritance {
	public static void main(String[] args) {
		Pandu pandu = new Pandu();
		pandu.run();
		pandu.Bark();
		
	}

}
