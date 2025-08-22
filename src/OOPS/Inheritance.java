package OOPS;
class Animal{
	void Eat() {
		System.out.println("Animals is Eating");
	}
}
class Dog extends Animal{
	void Bark() {
		System.out.println("Dog is Barking");
	}
}
public class Inheritance {
	public static void main(String[] args) {
		Dog obj=new Dog();
		obj.Eat();
		obj.Bark();

	}

}
