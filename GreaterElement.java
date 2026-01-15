//Challenge 3: Count Elements Greater Than First Element
//Problem Statement
//You are given an array of integers.
// Write a Java program to count how many elements are greater than the first element of the array.

package Assignment6;

import java.util.Scanner;

public class GreaterElement {

	public static void main(String[] args) {
		
		      //reading input from user
				Scanner read=new Scanner(System.in);
				System.out.print("Enter the length of array:- ");
				int len=read.nextInt();
				
				int counter=0;
				
				//reading the elements in array from user
				System.out.print("Enter elements in array: ");
				int arr[]=new int[len];
				
				for(int i=0;i<len;i++) {
					arr[i]=read.nextInt();
				}
             
				//condition
				for(int i=0;i<arr.length;i++) {
					if(arr[i]>arr[0]) {
						counter++;
					}
				}
				System.out.println("Element Greater than "+arr[0]+" is  "+counter);
				read.close();
	}

}
