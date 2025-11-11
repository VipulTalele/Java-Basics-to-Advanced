public class CompoundInterest {

    public static void main(String[] args) {
        
        double p = Double.parseDouble(args[0]); 
        double r = Double.parseDouble(args[1]); 
        int n = Integer.parseInt(args[2]);      
        int t = Integer.parseInt(args[3]);      
    

        double A = p * Math.pow((1 + r / n), n * t);

       
        double CI = A - p;

        
        System.out.println("Principal = " + p);
        System.out.println("Rate of Interest = " + (r * 100) + "%");
        System.out.println("Compounds per year = " + n);
        System.out.println("Time = " + t + " years");
        System.out.printf("Total Amount = %.2f%n", A);
        System.out.printf("Compound Interest = %.2f%n", CI);
    }
}
