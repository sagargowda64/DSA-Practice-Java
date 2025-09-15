package TMF;

public class LongestSubArray_Aproach1 {

	public static void main(String[] args) {
		int arr[] = { 1, 2, 0, 1, 2, 1, 3, 1, 7 };
		int k = 6;

		int longest = 0;
		for (int i = 0; i < arr.length; i++) {
			int sum = 0;
			for (int j = i; j < arr.length; j++) {
				sum += arr[j];
				if (sum == k) {
					longest = Math.max(longest, (j - i) + 1);
				}
			}
		}
		System.out.println(longest);

	}

}
