// задание 8
public class printString {
    public static void printString(String text, int count) {
        for (int i = 0; i < count; i++) {
            System.out.println(text);
        }
    }
    public static void main(String[] args) {
        printString("Привет!", 3);
    }
}