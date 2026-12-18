package svpp;
class D{
	void run() {
		System.out.println("running");
		}
	}
class E extends D{
	void stop() {
		System.out.println("stopped");
		}
	}
class C extends E{
	void dance() {
		System.out.println("Dancing");
	}
}
public class Demo7 {
	public static void main(String[] args) {
		C c=new C();
		c.run();
		c.stop();
		c.dance();
	}
}

