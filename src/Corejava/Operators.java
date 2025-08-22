package Corejava;

public class Operators {

	public static void main(String[] args) {
		
		//Arithmetic Operators
		int a=1;
		int b=2;
		System.out.println(a+b);
		System.out.println(a-b);
		System.out.println(a*b);
		System.out.println(a/b);
		System.out.println(a%b);
		
		//Comparison Operators
		
		System.out.println(a>b);
		System.out.println(a<b);
		System.out.println(a!=b);
		System.out.println(a==b);

		//Logical operators
		
		boolean p=true; 
		boolean q=false;
		System.out.println(p&&q);
		System.out.println(p||q);
		System.out.println(!p);
		System.out.println(!q);
		
		//Incremental & decremental Operators
		
		int i=10;
		i++;
		System.out.println(i); //11
		i--;
		System.out.println(i); //10
		i+=5;
		System.out.println(i); //15
		++i;
		System.out.println(i); //16
		--i;
		System.out.println(i); //15
		i=i+2;
		System.out.println(i); //17
		i-=1;
		System.out.println(i); //16
		
	}

}
