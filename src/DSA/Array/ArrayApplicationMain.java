package DSA.Array;

import java.util.Arrays;

public class ArrayApplicationMain {
	public static void main(String[] args)
	{
	
	//QUESTION 1 — Find Second Largest Element
		
//		Input:  [10, 20, 30, 40]
//		Output: 30
//		int[] Input={10, 20,30, 40,77,13,23,88,71,16};
//		
//		ArrayLogics arrayLogic=new ArrayLogics();
//		
//		System.out.println("Second Largest Element : "+arrayLogic.getSecondLargestValue(Input));

		//QUESTION 2 — Reverse an Array (In-Place)
//		Input:  [1, 2, 3, 4]
//		Output: [4, 3, 2, 1]
//		int[] Input2={90, 20,30,90,77,13,23,88,71,86};
//		ArrayLogics arrayLogic=new ArrayLogics();
//		
//		int[] answer=arrayLogic.reverseArray(Input2);
//		System.out.println("Reversed Array : "+ Arrays.toString(answer)); // Arrays.toString(answer) is important for output 
	
		//Question 3-Write a Java method to check whether an array is sorted in ascending order.
		
//		            Do not sort the array
//		            Just check
//					Use single loop
//					Time complexity should be O(n)
		
//		Input:  [1, 2, 3, 5]
//		Output: true
		
//		int[] Input3= {1, 2, 3, 5};
//		ArrayLogics arrayLogic=new ArrayLogics();
//		System.out.println("Is Array sorted in Ascending order : "+ arrayLogic.isArraySortedInASC(Input3));
//		System.out.println("Is Array sorted in descending order : "+ arrayLogic.isArraySortedInDSC(Input3));
	
		//Question 4 — Move All Zeros to the End (In-Place)
		//Input:  [0, 1, 0, 3, 12]
		//Output: [1, 3, 12, 0, 0]
		
//		int[] Input= {0, 1, 0, 3, 12};
//		ArrayLogics arrayLogic=new ArrayLogics();
//		int[] answer=arrayLogic.moveZerotoEnd(Input);
//		System.out.println("Moved zero to end : "+ Arrays.toString(answer)); // Arrays.toString(answer) is important for output 
		
		//Question 5 Find the Missing Number
//		Input:  [9,6,4,2,3,5,7,0,1]
//		Output: 8
//		
//		No sorting ,Space complexity: O(1)
//		No extra array ,Time complexity: O(n)

		int[] input5= {9,6,4,2,3,5,7,0,1};
		ArrayLogics arrayLogic=new ArrayLogics();
		System.out.println("Missing number in array : "+ arrayLogic.findMissingNumber(input5));
	}

}
