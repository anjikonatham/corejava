package svpp;
class Calculator1{
	void add(int a) {
		System.out.println(a);
	}
	void add(int a,double d) {
		System.out.println(a+d);
	}
	void add(int a,double d,String c) {
		System.out.println(a+d+c);
	}
}
public class Demo10 {
public static void main(String[] args) {
	Calculator1 c=new Calculator1();
	c.add(10);
	c.add(10,20.5);
	c.add(10,15.5,"Hello");
}
}
