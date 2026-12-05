package conditional_statements;
	import java.util.*;
	public class q3{
		public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			int a=sc.nextInt();
			int b=sc.nextInt();
			int c=a-b;
			System.out.println("the difference number is :"  + c);
			if(c%2==0) {
				System.out.println("the number is even :"  + c);
			}
			else {
				System.out.println("the number is odd :"  + c);
			}
	}

}
