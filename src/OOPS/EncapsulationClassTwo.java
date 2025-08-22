package OOPS;

public class EncapsulationClassTwo {

	public static void main(String[] args) {
		EncapsulationClassOne obj=new EncapsulationClassOne();
		//Setting values of the variables
		obj.setAge(12);
		obj.setName("Anitha");
		System.out.println("My Name is:" + obj.getName());
		System.out.println("My Age is:" + obj.getAge());

	}

}
