package TMF;


//Only for +ve and Zero 	
public class LongestSubArray_Optimal {

	public static void main(String[] args) {

		int arr[] = { 1, 2,0, 1, 2, 1, 3, 1,7 };

		int k = 6;
		int right = 0;
		int left = 0;
		int sum = 0;
		int longest = 0;
		int Countsubarray=0;
		
		while (right < arr.length) {
			sum+=arr[right];
			
			while (left <= right && sum > k) {
				sum -= arr[left];
				left++;
			}

			if (sum == k) {
				Countsubarray++;
				longest = Math.max((right - left) + 1, longest);
			}
			right++;
			
		}
System.out.println("Number Of Subarrys are:"+Countsubarray);
System.out.println("Longest subarray length = " + longest);
	}

}
