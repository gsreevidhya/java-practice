// Right aligned square printing
import java.util.Scanner;
class RightAlignedSquare
{ public static void main( String args[])
  { Scanner s= new Scanner( System.in );
    System.out.println("Enter the size of the square");
	int n=s.nextInt();
	int count=n;
	for(int i=1;i<=n;i++)
	{  for(int j=1;j<=count-1;j++)
	   { System.out.print(" ");
	    }
		count=count-1;
		for(int k=1;k<=n;k++)
		{System.out.print("*");}
		System.out.println();}
		}
		}
	   