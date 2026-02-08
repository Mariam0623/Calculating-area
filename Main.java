class Circle {
    private double radius;

    public Circle(double r) {
        radius = r;
    }
    public double getRadius() {
        return radius;
    }
    public double area() {
        return 3.14 * radius * radius;
    }
    public double circumference() {
        return 2 * 3.14 * radius;
    }
}

class Main {
    public static void main(String[] args) {
        Circle circle = new Circle(6.0);

        System.out.println("Circle Radius: " + circle.getRadius());
        System.out.println("Circle Area:  " + circle.area());
        System.out.println("Circle Circumference: " + circle.circumference());
        

    }
}