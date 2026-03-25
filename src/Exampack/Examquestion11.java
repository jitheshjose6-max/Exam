package Exampack;
class Calculator{
	int x;
	int y;
	double a;
	double b;
	int z;
	Calculator(int x,int y,int z) {
		this.x=x;
		this.y=y;
		this.z=z;
	}
	Calculator(int x,int y) {
		this.x=x;
		this.y=y;
	}
	Calculator(double a,double b) {
		this.a=a;
		this.b=b;
	}
	void display() {
		System.out.println("Result of three integers : "+x*+y*+z);
		System.out.println("Result of two integers: "+x*+y);
		System.out.println("Result of two double : "+a*+b);
	}
}
public class Examquestion11 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Calculator c = new Calculator(2.0, 4.0);
		Calculator v = new Calculator(5, 8);
		Calculator j = new Calculator(8, 2, 10);
		c.display();
		v.display();
		j.display();
	}

}
