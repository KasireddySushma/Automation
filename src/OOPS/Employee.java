package OOPS;

public class Employee {
    int EmpId;
    String EName;
    String EJob;
    int Esal;
    
    Employee(String EName,int Empid,String Ejob,int Esal)
    {
    	this.EName=EName;
    	this.EmpId=EmpId;
    	this.EJob=EJob;
    	this.Esal=Esal;
    }
    void Display()
    {
    	System.out.println("Employee Id is :"+EmpId);
    	System.out.println("Employee Id is :"+EName);
    	System.out.println("Employee Id is :"+EJob);
    	System.out.println("Employee Id is :"+Esal);
    }
    void show() {
    	System.out.println("Next employee Data:");
    }
	public static void main(String[] args) {
		Employee Emp1=new Employee("sushma",531,"Tester",90000);
		Emp1.Display();
		Emp1.show();
		
		Employee Emp2=new Employee("Pasaana",532,"Tester",90000);
		Emp2.Display();
		Emp2.show();
		
		Employee Emp3=new Employee("Varun",533,"Tester",90000);
		Emp3.Display();
		Emp3.show();

		
	}

}
