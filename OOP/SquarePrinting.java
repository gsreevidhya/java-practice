// Square pattern printing
import java.util.Scanner;
class PrintSquare
{ public static void main(String args[])
  { Scanner s= new Scanner(System.in);
    System.out.println("Please enter the size of a square");
	int n=s.nextInt();
	for(int i=1;i<=n;i++)
	 { 
	   for(int j=1;j<=n;j++)
	    {System.out.print("* "); }
	
	System.out.println();
		}
		}
		}