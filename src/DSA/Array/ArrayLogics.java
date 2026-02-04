package DSA.Array;

public class ArrayLogics {
	
	public int getSecondLargestValue(int[] input)
	{
//		Input:  [10, 20, 30, 40]
//		Output: 30
		int largestValue=0;
		int secondLargestValue=0;
		
//		int largest = Integer.MIN_VALUE;      use when input array value is negative
//	    int secondLargest = Integer.MIN_VALUE;
		
		for(int num:input)
		{
			if(num>largestValue)
			{
				secondLargestValue=largestValue;
				largestValue=num;
				
			}
			else if (num>secondLargestValue && num != largestValue) {
				secondLargestValue=num;
							
			}
			
		}

		if(secondLargestValue==0) //(secondLargest == Integer.MIN_VALUE) use when input array value is negative
		{
			return -1;
		}
		else
		{
			return secondLargestValue;
		}
		
	}
	
	
	public int[] reverseArray(int[] input)
	{
		//	Input:  [1, 2, 3, 4]
        //	Output: [4, 3, 2, 1]
		
		if(input ==null || input.length<1)
		{
			return input;
		}
		
		int start=0;
		int end=input.length-1;
		while(start<end)
		{
			int temp=input[start];
			input[start]=input[end];
			input[end]=temp;
			
			start++;
			end--;
			}

		return input;
	
	}
	
	public boolean isArraySortedInASC(int[] input)
	{
//		Input:  [1, 2, 3, 5]
//		Output: true
		
//		int start=0;
//		int end=input.length-1;     Two pointer is not useful here
//		
//		while(start<end)
//		{
//			if(input[start]<input[end])
//			{
//				return true;
//			}
//			start ++;
//			end --;
//			
//		}
		  if (input == null || input.length <= 1) {
		        return true;
		    }
		
		for(int num=0;num<input.length-1;num++)
		{
			if(input[num]>input[num+1])
			{
				return false;
			}
		}
		return true;
	}
	public boolean isArraySortedInDSC(int[] input)
	{
//		Input:  [1, 2, 3, 5]
//		Output: false
		
//		     Two pointer is not useful here
		

		  if (input == null || input.length <= 1) {
		        return true;
		    }
		
		for(int num=0;num<input.length-1;num++)
		{
			if(input[num]<input[num+1])  //  desending order logic 
			{
				return false;
			}
		}
		return true;
	}
	
	public int[] moveZerotoEnd(int[] input)
	{                                                                   
		//Input:  [0, 1, 0, 3, 12]
		//Output: [1, 3, 12, 0, 0]                              
		      
		
		    int pos=0; //position for next non zero                                                             
		    for(int i=0;i<input.length;i++)
		    {
		    	if(input[i]!=0)
		    	{
		    		int temp=input[pos];
		    		input[pos]=input[i];
		    		input[i]=temp;
		    		pos++;
		    	}
		    	
		    }
		    
			    return input;                                                        
		
	}
	
	
	public int findMissingNumber(int[] input)
	{
//		Expected sum = n * (n + 1) / 2
//		Actual sum   = sum of array elements
//		Missing      = Expected - Actual
		
//		Input:  [9,6,4,2,3,5,7,0,1]
//		Output: 8
		int n=input.length;
		int expectedsum=n * (n + 1) / 2;
		
		int actualsum=0;
		for(int num:input)
		{
			actualsum+=num;
		}
		
	
		return expectedsum-actualsum;
	}
	
}