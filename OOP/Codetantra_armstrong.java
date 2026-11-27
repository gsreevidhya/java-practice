// Armstrong number
import java.util.Scanner;
class Armstrong
{ public static void main( String args[])
	{ Scanner s= new Scanner( System.in);
	  System.out.println("Please enter the number");
	  int n= s.nextInt();
	  int digit=0;
	  int sum=0;
	  int temp=n;
	  if(n>0)
	  {do
	  {  
	    digit=digit+1;
	    temp=temp/10;
		
	  }
	  while(temp>0); 
	  temp=n;
	  do{ int number= temp%10;
	      int pow=1;
		  for(int i=1;i<=digit;i++)
		  { pow=pow*number;}
	       sum=sum+pow;
		   temp=temp/10;
	  }
	  while(temp>0);
	  if(sum==n)
	  { System.out.println("Armstrong number");}
  else
  {System.out.println("Not an Armstrong number");}
	}
	else
	{System.out.println("Please enter a positive number");}
	}
}