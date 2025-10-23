package DSA.Sorting;
import java.util.*;
public class bubbleSort {
	
	public static int[] normalBubbleSort(int [] numbers) {
		if (!(numbers instanceof int[])) {
			throw new IllegalArgumentException("Inavlid Type");
		}
		for(int i =0; i<numbers.length-1; i++) {
			for (int j=0; j<(numbers.length-i-1); j++)
			{
				if (numbers[j] >numbers[j+1]) {
					int temp = numbers[j];
					numbers[j] = numbers[j+1];
					numbers[j+1] = temp;
				}
			}
		}
		return numbers;
	}
	
	public static int [] optimizedBubbleSort(int [] numbers) {
		if (!(numbers instanceof int[])) {
			throw new IllegalArgumentException("Invalid Type");
		}
		
		for(int i=0; i<numbers.length; i++) {
			boolean swapped = false;
			for(int j=0; j<(numbers.length-i-1); j++) {
				if (numbers[j] > numbers[j+1]) {
					int temp = numbers[j];
					numbers[j] = numbers[j+1];
					numbers[j+1] = temp;
					swapped= true;
					if (swapped == false)
						break;
				}
			}
		}
		return numbers;
	}
	
	public static int[] recursiveBubbleSort(int [] numbers) {
		return recursiveBubbleSort(numbers, numbers.length);
	}
	
	private static int[] recursiveBubbleSort(int[] numbers, int n) {
		
		if (n==1)
			return numbers;
		for (int i = 0; i < n - 1; i++) {
            if (numbers[i] > numbers[i + 1]) {
                int temp = numbers[i];
                numbers[i] = numbers[i + 1];
                numbers[i + 1] = temp;
            }
        }
        return recursiveBubbleSort(numbers, n - 1);
	}

	public static void main(String[] args) {
		
		int [] myArray = {1, 21, 3, 78, 22, 11};
		System.out.println(Arrays.toString(bubbleSort.normalBubbleSort(myArray)));
		
		myArray = new int[]{1, 21, 3, 78, 22, 11};
		System.out.println(Arrays.toString(bubbleSort.optimizedBubbleSort(myArray.clone())));
		
		myArray = new int[]{1, 21, 3, 78, 22, 11};
		System.out.println(Arrays.toString(bubbleSort.recursiveBubbleSort(myArray.clone())));
	}

}
