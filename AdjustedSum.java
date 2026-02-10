import java.util.Scanner;
public class AdjustedSum{
public static void main(String[] args){

int sum=0;
Scanner sc=new Scanner(System.in);
System.out.println("ENter the size of array");
int n=sc.nextInt();
int[] arr=new int[n];
System.out.println("ENter array values");
for(int i=0;i<n;i++){
arr[i]=sc.nextInt();
}
for(int i=0;i<n;i++){
if(arr[i]%2==0){
sum +=arr[i];
}else {
sum-=arr[i];
}
}
System.out.println("Final Adjusted Sum: "+sum);
}
}