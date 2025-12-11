package interfaces.ineuron;
interface Bank{
	void AtmPin();
	void MobNo();
}
abstract class Customer1 implements Bank
{
	public  void AtmPin() {
		System.out.println("123123");
	}
		
}
class Customer2 extends Customer1
{
	@Override
	public void MobNo() {
		System.out.println("99999");
	}
}

public class Case3 {
	public static void main(String[] args) {
		Customer1 c=new Customer2(); // Loose Coupling
		c.AtmPin();c.MobNo();
		
	}

}
