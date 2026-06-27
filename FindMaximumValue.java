/**
 * A Java program to find the maximum value in an array.
 */

import java.util.*;
public class FindMaximumValue {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
        // Read the size of the array
        System.out.print("Enter the number of elements: ");
		int n = sc.nextInt();

        // Create an array to store user input
		int arr[] = new int[n];
		
        // Read array elements from the user
        System.out.println("Enter " + n + " integer elements:");
		for (int i=0; i<arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		
        // Find the maximum value in the array
		int max = arr[0];
		for (int i=0; i<arr.length; i++) {
			if (arr[i] > max) {
				max = arr[i];
			}
		}
		
		// Display the array
		System.out.print("Array: [");
		for (int i=0; i<arr.length; i++) {
			System.out.print(arr[i]);
			if (i < arr.length-1) {
				System.out.print(", ");
			}
		}
		System.out.println("]");
		
		// Display the maximum value
		System.out.println("Maximum value in the array: " + max);
		sc.close();
	}
}
