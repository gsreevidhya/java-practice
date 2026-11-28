//palindrome
import java.util.Scanner;
class Palindrome
{ public static void main( String args[])
  { Scanner s= new Scanner(System.in);
    System.out.println("Please enter the number");
	int n= s.nextInt();
	int temp=n;
	int reverse=0;
	int digit=0;
	do
	{ digit=digit+1;
	 temp=temp/10;
	  }
	  while(temp>0);
	  temp =n;
	  do
	  { int number= temp%10;
	    int pow=1;
		for( int i=digit-1;i>0;i--)
		 { pow=pow*10;}
		 reverse= reverse+number*pow;
		 digit=digit-1;
		 temp=temp/10;
		 }
		 while(digit>0);
		 if( n==reverse)
		 { System.out.println("Palindrome");}
		 else
		 {System.out.println("Not a palindrome");}
		 }
		 }
		 
		 