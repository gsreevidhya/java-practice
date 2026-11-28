// Alphabet Printing
import java.util.Scanner;
class AlphabetPrinting
{ public static void main( String args[])
 { Scanner s = new Scanner( System.in);
   System.out.println("Please enter the alphabet");
   char ch= s.next().charAt(0);
   int n= (int)ch;
   int iterate= n-96;
   int count=1;
   for( int i=1;i<=iterate;i++)
   { 
      { for(int j=1;j<=count;j++)
	      { char c= (char)(96+count);
		     System.out.print(c);}
			 System.out.println();
			 count= count+1;}
			 
			 }
			 }
}