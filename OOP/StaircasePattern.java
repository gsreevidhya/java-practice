// staircase pattern printing 
import java.util.Scanner;
class StaircasePattern
{ public static void main( String args[])
  { Scanner s= new Scanner( System.in);
    System.out.println("Please enter the no.of steps");
	int n= s.nextInt();
	int count=1;
	for( int i=1;i<=n;i++)
	{ for(int j=1;j<=count;j++)
	    { System.out.print("*");}
		 count=count+1;
		 System.out.println();}
		 }
		 }