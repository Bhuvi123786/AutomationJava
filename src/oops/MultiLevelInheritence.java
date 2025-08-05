 package oops;
 class bhuvi{
	void showroom() {
		System.out.println("Bhuvi went to showroom");
	}
}
class buyCar extends bhuvi{
	void buyingcar() {
		System.out.println("Bhuvi bought new car");
	}
}
class wentoutside extends bhuvi{
	void drive() {
		System.out.println("Bhuvi driving the car");
	}
}


public class MultiLevelInheritence {
	public static void main(String[] args) {
		
		wentoutside bhu = new wentoutside();
		buyCar buy = new buyCar();
		bhu.showroom();
		buy.buyingcar();
		bhu.drive();
	}

}
