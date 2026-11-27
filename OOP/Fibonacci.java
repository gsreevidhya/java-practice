// fibonacci series
import java.util.Scanner;
class Fibonacci
{ public static void main( String args[])
  { Scanner s= new Scanner(System.in);
    System.out.println("Please enter the number of fibonacci terms to be printed");
	int n= s.nextInt();
	int a=0;
	  int b=1;
	  if(n==0)
	  {System.out.println(a);}
      else if(n==1)
	  {System.out.println(a);
	  System.out.println(b);}
	  else if(n>2)
	
	{for(int i=1;i<=n-2;i++)
	{ int c=a+b;
	  System.out.println(c);
	  a=b;
	  b=c;}
	  }
	  else
	  {System.out.println("Please enter a positive integer");}
  }
	  }
	  