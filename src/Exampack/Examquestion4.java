package Exampack;
interface printable{
	void print();
}
interface showable{
	void show();
}
public class Examquestion4 {
	public void print(){
		System.out.println("A book is now printing");
	}
	public void show() {
		System.out.println("A book is now showing");
	}
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Examquestion4 b = new Examquestion4();
		b.print();
		b.show();
	}

}
