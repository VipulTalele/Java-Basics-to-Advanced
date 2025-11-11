public class CircleArea {
    public static void main(String[] args) {
        
    
        double radius = Double.parseDouble(args[0]);

        
        double area = Math.PI * radius * radius;

     
        System.out.println("Radius = " + radius);
        System.out.println("Area of Circle = " + area);
    }
}
