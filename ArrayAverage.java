/**
 * A Java program to calculate the average of array elements.
 */

import java.util.*;
public class ArrayAverage {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
        // Read the size of the array
        System.out.print("Enter the number of elements: ");
		int n = sc.nextInt();
        
        // Create an array to store user input
		int[] arr = new int[n];
		
        // Read array elements from the user
        System.out.println("Enter " + n + " integer elements:");
		for (int i=0; i<arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		
         // Calculate the sum of all array elements
		double sum = 0;
		for (int i=0; i<arr.length; i++) {
			sum += arr[i];
		}

        // Calculate the average of the array elements
		double avg = sum / arr.length;
		
        // Display the array
		System.out.print("Array: [");
		for (int i=0; i<arr.length; i++) {
			System.out.print(arr[i]);
			if (i < arr.length-1) {
				System.out.print(", ");
			}
		}
		System.out.println("]");
		
        // Display the calculated average
		System.out.println("Average of array elements: " + avg);
	}
}
