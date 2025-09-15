package TMF;

//Kadane's Approach
public class LongestSubArray_With_MaxSum_Optimal {

	public static void main(String[] args) {
		int arr[] = { -1, -2, -1, 2, -1, 4 };

		int sum = 0;
		int Maxi = Integer.MIN_VALUE;
		for (int i = 0; i < arr.length; i++) {
			sum += arr[i];
			Maxi = Math.max(Maxi, sum);

			if (sum < 0) {
				sum = 0;
			}
		}
		System.out.println(Maxi);
	}

}
