// Median of an array
import java.util.Scanner;
class ArrayMedian
{ public static void main( String args[])
  { Scanner s= new Scanner(System.in);
    System.out.println("Enter the size of the array");
	int size=s.nextInt();
	int arr[]= new int[size];
	System.out.println("Please enter array elements");
    for( int i=0;i<size;i++)
	{ arr[i]=s.nextInt();}
	if(size%2!=0)
	{ System.out.println(arr[size/2]);}
	else
	{ double median= (double)(arr[size/2]+arr[(size/2)-1])/2;
	  System.out.println(median);}
	  }
	  }