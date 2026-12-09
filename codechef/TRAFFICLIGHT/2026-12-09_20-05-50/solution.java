import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc=new Scanner(System.in);
		int a=sc.nextInt();
		int b=sc.nextInt();
		int c=sc.nextInt();
		int d=c%(a+b);
		if(d<a||d==0){
		    System.out.println("GREEN");
		}
		else{
		    System.out.println("RED");
		}

	}
}
