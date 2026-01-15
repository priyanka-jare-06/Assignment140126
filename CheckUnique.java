//Challenge 2: Check if All Elements Are Unique
//Problem Statement
//Given an array of integers, check whether all elements are unique.
// If any element repeats, print NO, otherwise print YES.

package Assignment6;

import java.util.Scanner;

public class CheckUnique {

	public static void main(String[] args) {
		
       //reading input from user
		Scanner read=new Scanner(System.in);
		System.out.print("Enter the length of array:- ");
		int len=read.nextInt();
		
		//reading the elements in array from user
		System.out.print("Enter elements in array: ");
		int arr[]=new int[len];
		
		for(int i=0;i<len;i++) {
			arr[i]=read.nextInt();
		}
		//checking condition
		System.out.print("Enter Element you want to check:- ");
		int ele=read.nextInt();
		boolean check=false;
		for(int i=0;i<arr.length;i++) {
			if(arr[i]==ele) {
				check=true;
			}
		}
		if(check==true) {
			System.out.println("No");
		}
		else {
			System.out.println("Yes");
		}
	}

}
