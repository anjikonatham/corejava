package svpp;

public class Student {
	String college;
	int age;
	Student(String college,int age){
		this.college=college;
		this.age=age;
	}
	void display() {
		System.out.println(college);
		System.out.println(age);
	}
public static void main(String[] args) {
	Student s=new Student("svpp",21);
	s.display();
	Student s1=new Student("abcd",19);
	s1.display();
}
}