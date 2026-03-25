package Exampack;
class Employee{
	String name;
	String desg;
	double sala;
	void initializing(String n , String d , double p) {
		this.name=n;
		this.desg=d;
		this.sala=p;
		}
	void displaydetails() {
		System.out.println("Name of the Employee : "+name);
		System.out.println("Designation of the Employee : "+desg);
		System.out.println("Salary of the Employee : "+sala);
	}
}
public class Examquestion6 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Employee e = new Employee();
		Employee t = new Employee();
		t.initializing("Kiran","Tester" , 30000.00);
		t.displaydetails();
		e.initializing("Abin", "Devolper", 35000.00);
		e.displaydetails();
	}

}
