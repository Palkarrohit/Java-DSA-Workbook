package DSA.slidingWindow;

import java.util.ArrayList;
import java.util.Deque;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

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
	
	public static List<Integer> getListOfNegativeSubArray(int[] input,int k)
	{
		
		Queue<Integer> que=new LinkedList<>();
		List<Integer> result=new ArrayList<>();
		
		for(int i=0;i<input.length;i++)
		{
			if(input[i]<0)
			{
				que.add(input[i]);
			}
			
			if(i >= k-1)
			{
				if(que.isEmpty())
				{
					result.add(0);
				}
				else
				{
					result.add(que.peek());
				}
				
				if(!que.isEmpty() && input[i-k+1]== que.peek())
				{que.poll();}
			}
			
			
			
		}
		
		
		
		return result;
	}
//====================================================================================================	
	
	public static List<Integer> getListOfMaxOfSubaary(int[]inputArray, int k)
	{
		Deque<Integer> deque=new LinkedList<>();
		List<Integer> answerList=new ArrayList<>();
		
		for(int i=0;i<inputArray.length;i++)
		{
			while(!deque.isEmpty()&& inputArray[deque.peekLast()]<inputArray[i])
			{
				deque.pollLast();
			}
			deque.addLast(i);
			
			if(deque.peekFirst()==i-k)
			{
				deque.pollFirst();
			}
			
			if(i>=k-1)
			{
				answerList.add(inputArray[deque.peekFirst()]);
			}
			
		}
		return answerList;
		
		
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}
