package conditional_statements;
	import java.util.*;
	public class q16{
		public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			int a=sc.nextInt();
			if((a%2==0) && (a%5==0) && (a%8!=0)) {
				System.out.println("the number div by 2,5");
				
			}
			else  {
				System.out.println("the number not");
			}
			
			
	}

}
