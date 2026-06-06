// задание 5
public class sumCheck {
    public static boolean sumCheck(int a, int b) {
        int sum = a + b;
        return sum >= 10 && sum <= 20;
    }
    public static void main(String[] args) {
        System.out.println(sumCheck(6, 10));
        System.out.println(sumCheck(1, 11));
        System.out.println(sumCheck(5, 4));
        System.out.println(sumCheck(15, 10));
    }
}