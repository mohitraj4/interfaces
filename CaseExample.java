package interfaces.ineuron;
interface Case{
	 void sing();
	 void dance();
}
class Singer implements Case
{
	@Override
	public void sing() {
		System.out.println("Arijit singh voice");
	}
	public void dance() {
		System.out.println("Public dancing");
	}
}
class Singer2 implements Case
{
	@Override
	public void sing() {
		System.out.println("Armaan malik voice");
	}
	public void dance() {
		System.out.println("influencer dancing");
	}
}
class Singer3 implements Case
{
	@Override
	public void sing() {
		System.out.println("Jubin  voice");
	}
	public void dance() {
		System.out.println("Singer  dancing");
	}
}


public class CaseExample {
	public static void main(String[] args) {
		Singer s=new Singer();
		s.dance();
		s.sing();
		System.out.println("==========================");
		Singer2 s2=new Singer2();
		s2.dance();
		s2.sing();
	}

}
