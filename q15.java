package conditional_statements;
	import java.util.*;
	public class q15{
		public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			int a=sc.nextInt();
			if((a%3==0) || (a%7==0)) {
				System.out.println("the number div by either 3 or 7");
				
			}
			else {
				System.out.println("the number not");
			}
			
			
	}

}
