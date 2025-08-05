package oops;

public class Encapsulation {
	
	private int age;
	private String name;
	
	public int getage() {
		return age;
	}
	public void setage(int age) {
		this.age=age;
	}
	
	public String getname() {
		return name;
	}
	public void setname(String name) {
		this.name=name;
	}
	public static void main(String[] args) {
		Encapsulation enc = new Encapsulation();
		enc.setage(25);
		enc.setname("Bhuvi");
		System.out.println("My Age is: "+enc.age);
		System.out.println("My name is: "+enc.name);

	}

}
