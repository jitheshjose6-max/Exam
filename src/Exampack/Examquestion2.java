package Exampack;
class Exampleclass{
	String title;
	String author;
	double price;
	void firstconstructor() {
		System.out.println("Title : Unknown");
		System.out.println("Author : Anonymous");
		System.out.println("Price : 0.00");
	}
	void secondconstructor(String t,String a) {
		this.title=t;
		this.author=a;
	}
	void thirdconstructor(String t , String a , double d) {
		this.title=t;
		this.author=a;
		this.price=d;
	}
	void displaydetails() {
		System.out.println("Title name : "+title);
		System.out.println("Book Author : "+author);
		System.out.println("Price : "+price);
	}
}
public class Examquestion2 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Exampleclass e = new Exampleclass();
		Exampleclass s = new Exampleclass();
		Exampleclass y = new Exampleclass();
		e.secondconstructor("Jungle Book", "R K");
		e.displaydetails();
		s.thirdconstructor("HarryPotter", "J K Rouling", 1200.00);
		s.displaydetails();
		y.firstconstructor();
	}

}
