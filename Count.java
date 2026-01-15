//Challenge 1: Count Positive, Negative and Zero Elements

package Assignment6;

import java.util.Scanner;

public class Count {

	public static void main(String[] args) {
		
		//reading input from user
		Scanner read=new Scanner(System.in);
		System.out.print("Enter the length of Array:-");
		int len=read.nextInt();
		
		int countPositive=0;
		int countNegative=0;
		int countZero=0;

		//reading elements in array from user
		System.out.print("Enter Elements in array : ");
		int[] arr=new int[len];
		
		for(int i=0;i<len;i++) {
			arr[i]=read.nextInt();
			}
		for(int i=0;i<arr.length;i++) {
			if(arr[i]>0) {
				countPositive++;
			}
			else if(arr[i]<0) {
				countNegative++;
			}
			else {
				countZero++;
			}
		}
		System.out.println("Positive : "+countPositive);
		System.out.println("Negative : "+countNegative);
		System.out.println("Zero : "+countZero);
		
		read.close();
	}

}
