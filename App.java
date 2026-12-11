package p1;

public class App {
    public static void main(String[] args) {

        // up casting 
        Shape b = new Circle(5, "Red", true);
        // down Casting 
        Circle c=(Circle) b;
        Circle downcast = new Circle();
        System.out.println("----- CIRCLE -----");
        System.out.println(c);
        System.out.println("Area: " + c.getArea());
        System.out.println("Perimeter: " + c.getPerimeter());


        Rectangle r = new Rectangle(5, 10, "Blue", true);

        System.out.println("\n----- RECTANGLE -----");
        System.out.println(r);
        System.out.println("Area: " + r.getArea());
        System.out.println("Perimeter: " + r.getPerimeter());


        Square s = new Square(5, "Green", true);

        System.out.println("\n----- SQUARE -----");
        System.out.println(s);
        System.out.println("Area: " + s.getArea());
        System.out.println("Perimeter: " + s.getPerimeter());
    }
}