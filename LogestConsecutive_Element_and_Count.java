package TMF;

public class LogestConsecutive_Element_and_Count {

	public static void main(String[] args) {
		int arr[]= {1,1,1,2,2,2,3,3,3};

		
		
		
		int maxCount=1;
		int currentCount=1;
		int maxElm=arr[0];
		
		for(int i=1;i<arr.length;i++) {
			if(arr[i]==arr[i-1]) {
				currentCount++;

			    if (currentCount > maxCount) {
	                maxCount = currentCount;
	                maxElm = arr[i];
	            }
			}
			else {
				currentCount=1;
			}
			
		}
		System.out.println("Element with longest streak: " + maxElm + " (count = " + maxCount + ")");

	}

}
