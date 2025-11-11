public class KmToMiles {
    public static void main(String[] args) {
        
     
        double kilometers = Double.parseDouble(args[0]);

       
        double miles = kilometers * 0.621371;

       
        System.out.println("Kilometers = " + kilometers);
        System.out.println("Miles = " + miles);
    }
}
