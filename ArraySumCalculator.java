/**
 * A Java program to calculate the sum of all elements in an array.
 */

import java.util.*;
public class ArraySumCalculator {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter 5 integer elements:");
		
		// Create an array to store user input
		int[] arr = new int[5];
		
		// Read array elements from the user
		for (int i=0; i<arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		
		// Calculate the sum of the array elements
		int sum = 0;
		for (int i=0; i<arr.length; i++) {
			sum = sum + arr[i];
		}
		
		// Display the array and its sum
		System.out.print("Array: [");
		for (int i=0; i<arr.length; i++) {
			System.out.print(arr[i]);
			if (i < arr.length-1) {
				System.out.print(", ");
			}
		}
		System.out.println("]");
		System.out.println("Sum of array elements: " + sum);
		sc.close();
	}
}
