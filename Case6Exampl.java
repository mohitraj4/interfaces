package interfaces.ineuron;
interface Ac{
	void ma();
}
interface Ab{
	void ma(int a);
}
class Testt implements Ac,Ab
{
	public void ma() {
		System.out.println("hii ");
	}
	
	public void ma(int a) {
		System.out.println("beautiful ");
	}
	
}


public class Case6Exampl {
	public static void main(String[] args) {
		Testt t=new Testt();
		t.ma();
		t.ma(89);
		
	}
	

}
