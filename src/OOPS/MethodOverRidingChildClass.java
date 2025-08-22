package OOPS;

public class MethodOverRidingChildClass extends MethodOverRidingParentClass{
	public void myMethod() {
		System.out.println("I am method from Child class");
	}

	public static void main(String[] args) 
	{
		/* When Parent class reference refer to the child class object
		 * then the method of the child class(overriding method)is called .
		 * This we call as runtime polymorphism */
		MethodOverRidingParentClass obj=new MethodOverRidingChildClass();
		//It calls the child class method myMthod()
        obj.myMethod();
        /* When Parent class reference refer to the parent class object
         * Then the method of parent class(overriden menthod) is called.
         */
        MethodOverRidingParentClass obj1=new MethodOverRidingParentClass();
        obj1.myMethod();
}
}


