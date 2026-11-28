// power calculation
import java.util.Scanner;
class PowerCalculation
{ public static void main(String args[])
  { Scanner s= new Scanner( System.in);
    System.out.println("Please enter the base");
	int base= s.nextInt();
	System.out.println("Please enter the exponent");
	int exp= s.nextInt();
	int power=1;
	if( exp!=1)
	{  
	  for( int i=1;i<=exp;i++)
	   { power= power*base;}
	   }
	   System.out.println(power);
	   }
	   }
	