package interfaces.ineuron;
interface A1
{
	void m1();
}

interface A2
{
	void m2();
}

interface A3 extends A1,A2  //ACCESS ALL THOSE PROPERTIES OF  INTERFACE A1,A2 USING THROUGH "EXTENDS" KEYWORD 
{
	void m3();
}

class Inject implements A3
{
	public void m1() {             //IMPLEMENTATION CLASS
		System.out.println("product");
	}
	public void m2() {
		System.out.println("green");
	}
	public void m3() {
		System.out.println("Yellow");
	}
}

public class Case5Exmpl {
	public static void main(String[] args) {
		Inject i=new Inject();
		i.m1();i.m2();i.m3();
	}

}
