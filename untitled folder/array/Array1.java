package array;

 // Q. Swap two numbers using temporary variable
 
public class Array1 {
	public static void main(String[] args){
		int a = 10;
		int b = 20 ;
		
		int temp = a;
		
		a = b;
		
		b = temp;
		
		System.out.println(b);
		System.out.println(a);
	}
}
