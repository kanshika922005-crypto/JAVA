package array;

import java.util.Arrays;
import java.util.Scanner;

public class Array_all_topic {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		int[] arr = new int[5];
		System.out.println("Enter 5 values:");
		for (int i = 0; i < arr.length; i++) {
			arr[i] = sc.nextInt();
		}
		System.out.println("\n Array elements:");
		for (int num : arr) {
			System.out.println(num + "");
		}
		int sum = 0;
		for (int n : arr)
			sum += n;
		double avg = sum / (double) arr.length;
		System.out.println("\n Sum=" + sum);
		System.out.println("\n Average=" + avg);
		int max = arr[0], min = arr[0];
		for (int n : arr) {
			if (n > max)
				max = n;
			if (n < min)
				min = n;

		}
		System.out.println("Max=" + max);
		System.out.println("Min=" + min);
		System.out.println("\n Enter value to search:");
		int key = sc.nextInt();
		boolean found = false;
		for (int i = 0; i < arr.length; i++) {
			if (arr[i] == key) {
				System.out.println(key + "found at position" + (i + 1));
				found = true;
				break;
			}
		}
		if (!found)
			System.out.println(key + "not found!");
		Arrays.sort(arr);
		System.out.println("\n Sorted Array:" + Arrays.toString(arr));
		int[] copy = Arrays.copyOf(arr, arr.length);
		System.out.println("Copied Array:" + Arrays.toString((copy)));
		int[][] mat = new int[2][2];
		System.out.println("\n Enter 4 values for2x2 matrix:");
		int total = 0;
		for (int i = 0; i < 2; i++) {
			for (int j = 0; j < 2; j++) {
				mat[i][j] = sc.nextInt();
				total += mat[i][j];
			}
		}

		System.out.println("\n matrix:");
		for (int i = 0; i < 2; i++) {
			for (int j = 0; j < 2; j++) {
				System.out.println(mat[i][j] + "");
			}
			System.out.println();
		}

		System.out.println("Matrix Total=" + total);
		sc.close();

	}
}
