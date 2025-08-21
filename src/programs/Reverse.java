package programs;

public class Reverse {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int a=10, b=20;
		System.out.println("The values of a and b before swapping: "+a+" " +b);
		a=a+b;
		b=a-b;
		a=a-b;
		
		System.out.println("The values of a and b after swapping: "+a+" " +b);
		

	}

}
