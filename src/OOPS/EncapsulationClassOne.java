package OOPS;

public class EncapsulationClassOne {
    // Variables declare as Private
	//This private variables can only accessed by public methods of class
	private int age;
	private String name;
	
	//Getter method to access private variable
	public int getAge(){
		return age;
		}
	public String getName() {
		return name;
	}
	//Setter methods to access private variables
	public void setAge(int inputAge) {
		age=inputAge;
		}
	public void setName(String inputName) {
		name=inputName;
	}
}
