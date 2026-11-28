//product of digits of a number
import java.util.Scanner;
class DigitProduct
{ public static void main( String args[])
  { Scanner s= new Scanner( System.in);
    System.out.println("Please enter the number");
	int n= s.nextInt();
	if(n>0)
	{ int temp=n;
	  int product=1;
	   do
	    { int number= temp%10;
		  product= product*number;
		  temp=temp/10;
		  }
		  while(temp>0);
		  System.out.println(product);
		  }
		  else
		  { System.out.println("Please enter a positive number");}
		  }
		  }
		  