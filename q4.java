package conditional_statements;
	import java.util.*;
	public class q4 {
		public static void main(String[] args) {
			Scanner sc=new Scanner(System.in);
			int a=sc.nextInt();
			if((a>=100 && a<=999)|| (a<=-100 && a>=-999)) {
				System.out.println("the given number is three digit:"  + a);
				
				
			}
			else {
				System.out.println("not a three digit number:"  + a);
			}
			
	}

}
