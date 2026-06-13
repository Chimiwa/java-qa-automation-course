public interface Shape {
    double area();
    default double perimeter() {
        return 0;
    }
    String fillColor();
    String borderColor();
}