public class Copyarray {
	
	public static void main(String[] args) {
		
		int arr1[] = {5, 10, 65, 85, 45};

		int arr2[] = new int[arr1.length];

		for(int i = 0; i < arr1.length; i++){

			arr2[i] = arr1[i];
		}

		System.out.println("Copied Array : ");

		for (int num : arr2){
			System.out.println(num);
		}
	}
}