import java.util.Scanner;
public class RotateArrayMaxDiff{
public static void main(String[] args){
int sum=0;
int k=1;
Scanner sc=new Scanner(System.in);
System.out.println("ENter the size of array");
int n=sc.nextInt();
int[] arr=new int[n];
System.out.println("ENter array values");
for(int i=0;i<n;i++){
arr[i]=sc.nextInt();
}

int N=arr.length;
k=k%N;
int[] rotated=new int[N];
for(int i=0;i<N;i++){
rotated[(i+k)%N]=arr[i];
}
int maxDiff=0;
for(int i=0;i<N-1;i++){
int diff=Math.abs(rotated[i]-rotated[i+1]);
maxDiff=Math.max(maxDiff,diff);
}
System.out.println("Maximum Absolute Difference:"+maxDiff);
} 
}