package DSA.slidingWindow;

public class LogicClass {
	
	public static Integer maxSumOfSubArray(int[] input,int k)
	{
		int totalSum=0;
		
		for(int i=0;i<k;i++)
		{
			totalSum+=input[i];
			
		}
		
		int maxSum=0;
		for(int j=k;j<input.length;j++)
		{
			totalSum=totalSum-input[j-k]+input[j];
			if(totalSum>maxSum)
			{
				maxSum=totalSum;
			}
			
		}
		
		return maxSum;
		
		
		
	}

}
