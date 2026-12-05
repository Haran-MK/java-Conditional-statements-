package conditional_statements;
	import java.util.*;
	public class q17{
		public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			int a=sc.nextInt();
			int b=sc.nextInt();
			int l=a%10;
			int c=b%10;
			if(l==c) {
				System.out.println("the number is same ");
			}
			else {
				System.out.println("the number is not same");
			}
	}

}
