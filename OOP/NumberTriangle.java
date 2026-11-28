// Number triangle printing
import java.util.Scanner;
class NumberTriangle
{ public static void main(String args[])
  { Scanner s= new Scanner(System.in);
    System.out.println("Please enter the number");
	int n= s.nextInt();
	int count=1;
	int loop=1;
	for( int i=1;i<=n;i++)
	{ for( int j=1; j<=loop;j++)
	   { System.out.print(count+" ");
	     count++;}
		 System.out.println();
		 loop++;
		 }
		 }
		 }