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
		    List<Integer> a=new ArrayList<>();
		    int i;
		    for(i=0;i<n;i++){
		        a.add(sc.nextInt());
		    }
		    Collections.sort(a);
		    int mn=a.get(0);
		    int s=0;
		    int ans=Integer.MAX_VALUE;
		    int k;
		    for(k=0;k<n;k++){
		        s=0;
		        for(i=0;i<n-k;i++){
		            s+=a.get(i);
		            
		        }
		        s+=2*k*mn;
		        ans=Math.min(ans,s);
		        
		    }
		    System.out.println(ans);
		    
		    
		}

	}
}
