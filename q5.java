package conditional_statements;
	import java.util.*;
	public class q5 {
		public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			int a=sc.nextInt();
			int b=sc.nextInt();
			int c=sc.nextInt();
			if(a>b && a>c) {
				System.out.println("a is greater number:"  + a);
				
			}
			else if(b>c && b>a) {
				System.out.println("b is greater number:"  + b);
				
			}
			else if(c>a && c>b) {
				System.out.println("cis greater number:"  + c);
				
			}
			else {
				System.out.println("jp");
			}
	}

}
