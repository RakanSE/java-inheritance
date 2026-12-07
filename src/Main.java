public class Main {
    public static void main(String[] args) {

        shape sh = new shape();
        System.out.println(sh);
        sh.setColor("red");
        sh.setFilled(false);
        System.out.println(sh);

        System.out.println("Color: " + sh.getColor());
        System.out.println("Filled: " + sh.isFilled());

        System.out.println("==============================");

        Circle c1 = new Circle(2.0, "blue", true);
        System.out.println(c1);
        System.out.println("Area: " + c1.getArea());
        System.out.println("Perimeter: " + c1.getPerimeter());

        System.out.println("==============================");

        Rectangle r1 = new Rectangle(3.0, 4.0, "yellow", false);
        System.out.println(r1);
        System.out.println("Area: " + r1.getArea());
        System.out.println("Perimeter: " + r1.getPerimeter());

        System.out.println("==============================");

        Square sq = new Square(5.0, "black", true);
        System.out.println(sq);
        System.out.println("Area: " + sq.getArea());
        System.out.println("Perimeter: " + sq.getPerimeter());

    }
}