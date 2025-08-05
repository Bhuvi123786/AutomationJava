package oops;

public class Employ {
	
	int EmpId;
	String Ename;
	String Ejob;
	int Esal;
	
	Employ(int EmpId,String Ename,String Ejob,int Esal){
		this.EmpId=EmpId;
		this.Ename=Ename;
		this.Ejob=Ejob;
		this.Esal=Esal;
	}
	
	void Display() {
		System.out.println(EmpId);
		System.out.println(Ename);
		System.out.println(Ejob);
		System.out.println(Esal);
	}
	void show() {
		System.out.println("Enter another Employ Details");
	}
	public static void main(String[] args) {
		Employ emp = new Employ(123,"Bhuvi","Testing",30000);
		emp.Display();
		emp.show();
		
	}

}
