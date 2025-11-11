public class Arraymax{

	public static void main(String[] args) {
		
		int arr[] = {3, 21, 4, 56, 95};

		int max = arr[0];

		for(int num : arr) {

			if(num > max){
				max = num;
			}
		}

		System.out.println("Maximum is : " +max);
	}
}