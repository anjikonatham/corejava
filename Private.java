package svpp;

class Student1 {
	private String name;
	private int age;
	Student1(String name,int age){
		this.name=name;
		this.age=age;
	}
	String getName() {
		return name;
	}
	int getAge() {
		return age;
	}
}
public class Private{
	public static void main(String[] args) {
		Student1 s=new Student1("Aadhi",19);
		String f=s.getName();
		int a=s.getAge();
		System.out.println(f);
		System.out.println(a);
	}
}