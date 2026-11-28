// mean of elements in an array
import java.util.Scanner;
class ArrayMean
{  public static void main( String args[])
  { Scanner s= new Scanner( System.in);
    System.out.println("Please enter the size of the array");
	int size= s.nextInt();
	int sum=0;
	int arr[] = new int[size];
	System.out.println("Please enter the array elements");
	for(int i=0;i<size;i++)
	 {  arr[i]= s.nextInt();
	    sum=sum+arr[i];
		}
		double mean= sum/size;
		System.out.println(mean);
		}
		}