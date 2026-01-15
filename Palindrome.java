//Challenge 4: Check if Array is Palindrome
//Problem Statement
//An array is said to be a palindrome if it reads the same from left to right and right to left.
// Write a Java program to check whether the given array is a palindrome.

package Assignment6;

import java.util.Scanner;

public class Palindrome {

	public static void main(String[] args) {
		
		//reading the length of array from user
		Scanner read=new Scanner(System.in);
		System.out.print("Enter the length of Array:- ");
		int len=read.nextInt();
		
        //reading the elements of array from user
		System.out.print("Enter the elements in array: ");
		int[] arr=new int[len];
		for(int i=0;i<len;i++) {
			arr[i]=read.nextInt();
		}
		//condition
		boolean result=false;
		for(int i=0;i<arr.length/2;i++) {
			if(arr[i]==arr[arr.length-1-i]) {
			  result=true;
			}
		}
		if(result==true) {
			System.out.println("Array is Palindrome");
		}
		else {
			System.out.println("Array is not Palindrome");
		}
		read.close();
	}

}
