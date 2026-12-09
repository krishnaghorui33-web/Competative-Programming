import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc=new Scanner(System.in);
		int krishna=sc.nextInt();
		while(krishna-->0){
		    int n=sc.nextInt();
		    int mn=Integer.MAX_VALUE;
		    int ans=0;
		    int[] a=new int[n];
		    int i;
		    for(i=0;i<n;i++){
		        a[i]=sc.nextInt();
		        mn=Math.min(a[i],mn);
		        ans+=mn;
		    }
		    System.out.println(ans);
		}

	}
}
