package TMF;

public class LeftRotateBYK_aproach2 {

	public static int[] reverse(int start, int end, int[] arr) {

		while (start <= end) {
			int temp = arr[start];
			arr[start] = arr[end];
			arr[end] = temp;
			start++;
			end--;
		}

		return arr;
	}

	public static void main(String[] args) {
		int arr[] = { 1, 2, 3, 4, 5, 6, 7 };
		int k = 2;

		reverse(0, k - 1, arr);
		reverse(k, arr.length - 1, arr);
		reverse(0, arr.length - 1, arr);

		for (int i = 0; i < arr.length; i++) {
			System.out.print(arr[i]+" ");
		}

	}

}
