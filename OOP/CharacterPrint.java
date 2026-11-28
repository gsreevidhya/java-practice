// Printing characters 
import java.util.Scanner;
class CharacterPrint
{ public static void main( String args[])
  { Scanner s= new Scanner(System.in);
    System.out.println("Please enter the the alphabet");
	char alp= s.next().charAt(0);
	int n= (int)alp;
	for(int i=97; i<=n;i++)
	{ char ch= (char)i;
       System.out.print(" "+ch);}
	}
	}