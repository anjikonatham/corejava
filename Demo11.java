package svpp;
class Animal1{
	void sound() {
		System.out.println("Animal makes sound");
	}
}
class Dog1 extends Animal1{
	void sound() {
		System.out.println("Dog barks");
	}
}
class Cat1 extends Animal1{
	void sound() {
		System.out.println("Cat meows");
	}
}
public class Demo11 {
	public static void main(String[] args) {
		Animal1 a;
		a=new Dog1();
		a.sound();
		a=new Cat1();
		a.sound();
	}
}
