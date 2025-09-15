package TMF;


//TC=O(N^2)
//SC=O(1)
public class LongestSubArray_With_MaxSum_Aproach1 {

	public static void main(String[] args) {

		int arr[] = { 1,-4,3,-1,4,-2,-5,3 };

		int MaxiSum = 0;

		for (int i = 0; i < arr.length; i++) {
			int sum = 0;
			for (int j = i; j < arr.length; j++) {
				sum += arr[j];
				MaxiSum = Math.max(sum, MaxiSum);
			}
		}
		System.out.println(MaxiSum);

	}
	
}
