package DSA.Basics;

public class BasicsRough {
	//Learning Topics
	/* 1.Loop understanding
	 * 2.Condition understanding
	 * 3.Pattern Printing
	 * 
	 * 
	 * 
	 * 
	 * */
	 
	public static void main(String[] args) {
		
//||||||||||| 3.Pattern Printing ||||||||||||||||||||||||||||||||||||||||
	//1.Pattern 1
//		1
//		12
//		123
//		1234
		for(int i=1;i<=4;i++)
		{
			for(int j=1;j<i;j++)
			{
				System.out.print(j);
			}
			System.out.println(i);
		}
		
		System.out.println("==========================================================");
		//2.Pattern 2
//		* * * * 
//		* * * 
//		* * 
//		* 
		
		for(int k=4;k>=1;k--)
		{
			for(int j=1;j<=k;j++)
			{
				System.out.print("* ");
			}
			System.out.println();
		}
		
		System.out.println("==========================================================");
		//2.Pattern 3
//		1
//		2 2
//		3 3 3
//		4 4 4 4
		for(int i=1;i<=4;i++)
		{
			for(int j=1;j<=i;j++)
			{
				System.out.print(i+" ");
			}
			System.out.println();
		}
		
		
		
	}
	
	

}
