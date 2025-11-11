public class CelsiusToFahrenheit {

	public static void main(String[] args) {
		
		double celsius = Double.parseDouble(args[0]);

		double fahrenheit = (celsius * 9.0 / 5.0) + 32;

		System.out.println("Celsius :"+ celsius);
		System.out.println("Fahrenheit :"+ fahrenheit);
	}
	
}