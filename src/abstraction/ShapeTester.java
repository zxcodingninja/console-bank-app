package abstraction;

public class ShapeTester {
    static void main(String[] args) {
        Shape rectangle = new Rectangle(5, 10);
        rectangle.print();
        System.out.println(rectangle.calculateArea());
    }
}
