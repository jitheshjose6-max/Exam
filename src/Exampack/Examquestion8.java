package Exampack;
abstract class Mployee{
	public abstract void CalculateSalary();
}
class Manager extends Mployee{
	@Override
	public void CalculateSalary() {
		// TODO Auto-generated method stub
		double bs = 35000.00;
		double pf = 1500.00;
		double dedu = 1000.00;
		System.out.println("Salary : "+(+bs + +pf + +dedu));
	}
}
class Devolper extends Mployee{

	@Override
	public void CalculateSalary() {
		// TODO Auto-generated method stub
		double bs = 30000.00;
		double pf = 1500.00;
		double dedu = 1000.00;
		System.out.println("Salary : "+(+bs + +pf + +dedu));
	}
	
}
public class Examquestion8 {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Mployee  m = new Manager();
		Mployee d = new Devolper();
		m.CalculateSalary();
		d.CalculateSalary();
		
	}

}