public class Arraymin {

	public static void main(String[] args) {
		
		int arr[] = {101, 45, 25, 985, 75};

		int min = arr[0];

		int max = arr[0];

		for (int num : arr){
			if(num < min){
				min = num;
			}
		}

		System.out.println("Minimum is : "+min);


		for (int num : arr){
			if(num > max){
				max = num;
			}
		}

		System.out.println("Maximum is : "+max);
	}

}