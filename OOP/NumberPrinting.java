// Number printing
import java.util.Scanner;
class NumberPrinting
{ public static void main( String args[])
 { Scanner s= new Scanner( System.in);
 System.out.println("Please enter the number");
   int n= s.nextInt();
   int loop=1;
   for( int i=1;i<=n;i++)
   { int count=1;
      for(int j=1;j<=loop;j++)
      { System.out.print(count);
		count++;}
		loop=loop+1;
		System.out.println();
		}
 }
}