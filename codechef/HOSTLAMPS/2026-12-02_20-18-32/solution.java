import java.util.*;
import java.lang.*;
import java.io.*;

class Codechef
{
	public static void main (String[] args) throws java.lang.Exception
	{
		// your code goes here
		Scanner sc=new Scanner(System.in);
		int t=sc.nextInt();
		while(t-->0){
		    int n=sc.nextInt();
		    int[] a=new int[n+1];
		    Arrays.fill(a,0);
		    for(int i=1;i<=n;i++){
		        for(int j=i;j<=n;j=j+i){
		            if(a[j]==0){
		                a[j]=1;
		            }
		            else{
		                a[j]=0;
		            }
		        }
		        if(a[i]==1&&i+1<=n){
		            if(a[i+1]==0){
		                a[i+1]=1;
		            }
		            else{
		                a[i+1]=0;
		            }
		        }
		    }int c=0;
		    for(int i=1;i<=n;i++){
		        if(a[i]==1){
		            c++;
		        }
		    }
		    System.out.println(c);
		}
		

	}
}
