// Inverted Right angle Triangle
import java.util.Scanner;
class InvertedTriangle
{ public static void main( String args[])
  { 
    Scanner s= new Scanner(System.in);
	System.out.println("Please enter the number");
    int n=s.nextInt();
	int loop=n;
	for( int i=1;i<=n;i++)
	 { for(int j=loop;j>=1;j--)
	     { System.out.print("*");}
		  loop=loop-1;
		  System.out.println();
		  }
		  }
		  }