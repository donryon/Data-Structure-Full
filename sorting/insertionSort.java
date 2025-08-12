package sorting;
import java.util.*;
public class insertionSort {
	    public static void insertionSort(int[] arr) {
	        for (int i = 1; i < arr.length; i++) {
	            int key = arr[i]; // Current element to insert
	            int j = i - 1;

	            // Shift elements that are greater than key
	            while (j >= 0 && arr[j] > key) {
	                arr[j + 1] = arr[j];
	                j--;
	            }

	            // Insert key into the correct position
	            arr[j + 1] = key;
	        }
	    }

	    public static void main(String[] args) {
	        Scanner sc = new Scanner(System.in);

	        // Input size
	        System.out.print("Enter the size of the array: ");
	        int size = sc.nextInt();

	        // Input elements
	        int[] arr = new int[size];
	        System.out.println("Enter " + size + " elements:");
	        for (int i = 0; i < size; i++) {
	            arr[i] = sc.nextInt();
	        }

	        // Sort array
	        insertionSort(arr);

	        // Output sorted array
	        System.out.println("Sorted array in ascending order:");
	        for (int num : arr) {
	            System.out.print(num + " ");
	        }
	        System.out.println();

	        sc.close();
	    }
}


