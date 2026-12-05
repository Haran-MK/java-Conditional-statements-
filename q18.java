package conditional_statements;
import java.util.*;
public class q18{
  public static void main(String [] args){
    Scanner sc=new Scanner(System.in);
      int a=sc.nextInt();
      if((a>=0 && a<=9) || (a<=-1 && a>=-9)) {
        System.out.println("a is single number:" +a);
      }
      else if((a>9 && a<=99) || (a<-9 && a>=-99)){
        System.out.println("is two digit:" +a);
      }
      else if((a>99 && a<=999) || (a<-99 && a>=-999)){
        System .out .println("is three digit :" +a);
      }
      else{
        System.out.println("can be four,five,six ....etc" +a);
      }
    
  }
}