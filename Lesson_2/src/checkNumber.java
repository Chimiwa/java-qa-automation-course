// задание 6
public class checkNumber {
    public static void checkNumber(int number) {
        if (number >= 0) {
            System.out.println("Число положительное");
        } else {
            System.out.println("Число отрицательное");
        }
    }
    public static void main(String[] args) {
        checkNumber(10);
        checkNumber(-5);
        checkNumber(0);
    }
}