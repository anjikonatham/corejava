package svpp;
class G{
	int num=10;
	void run() {
		System.out.println("running");
		}
	}
class F extends G{
	void run() {
		System.out.println("stopped");
		super.run();
		}
	void stop() {
		System.out.println("Dancing");
	}
}
public class Super{
	public static void main(String[] args) {
		C c=new C();
		c.run();
		c.stop();
		c.dance();
	}
}

