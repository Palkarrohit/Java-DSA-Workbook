package DSA.slidingWindow;

public class SlidingWindowApp {
	
    public static void main(String[] args) {
    	//01. Find maximum sum of subarray of size K
    	int[] arr = {2,1,5,1,3,2};
    	int k = 3;
    	System.out.println("01.Find maximum sum of subarray of size K : "+LogicClass.maxSumOfSubArray(arr, k));
	
    	
    	System.out.println("***********************************************");
    	//02. Find list of -ve elements of subarray of size K
    	int[] arr2 = {2,-1,5,1,-3,2,7,9,-2,6};
    	int k2 = 4;
    	System.out.println("02. Find list of -ve elements of subarray of size K : "+LogicClass.getListOfNegativeSubArray(arr2, k2));
	
    	System.out.println("***********************************************");
    	//03. Find list of max elements of subarray of size K
    	int[] arr3 = {2,-1,5,1,-3,2,7,9,-2,6};
    	int k3 = 3;
    	System.out.println("03. Find list of max elements of subarray of size K : "+LogicClass.getListOfMaxOfSubaary(arr3, k3));
	
  }
}
