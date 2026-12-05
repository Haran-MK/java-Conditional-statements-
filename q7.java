package conditional_statements;
	import java.util.*;
	public class q7{
		public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			int a=sc.nextInt();
			int l=a%10;
			if(l%3==0) {
				System.out.println("the number is div by 3");
			}
			else {
				System.out.println("the  number not div by 3");
			}
	}

}
