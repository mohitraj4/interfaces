package interfaces.ineuron;
class People1{
	public void btech() {
		System.out.println("Completed degree");
	}
}
interface Graduation{
	void mba();
}
class People2 extends People1 implements Graduation
{

	public void mba() {
		System.out.println("Pursing");
	}
}

public class Case4 {
	public static void main(String[] args) {
		People2 p=new People2();
		p.btech();
		p.mba();

	}

}
