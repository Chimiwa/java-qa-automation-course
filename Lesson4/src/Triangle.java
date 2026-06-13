public class Triangle implements Shape {
    private double a;
    private double b;
    private double c;
    private String fillColor;
    private String borderColor;
    public Triangle(double a, double b, double c,
                    String fillColor,
                    String borderColor) {

        this.a = a;
        this.b = b;
        this.c = c;
        this.fillColor = fillColor;
        this.borderColor = borderColor;
    }
    @Override
    public double area() {

        double p = (a + b + c) / 2;

        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }
    @Override
    public double perimeter() {
        return a + b + c;
    }
    @Override
    public String fillColor() {
        return fillColor;
    }
    @Override
    public String borderColor() {
        return borderColor;
    }
}