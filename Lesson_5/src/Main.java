 public class ArraySizeException extends Exception {
        public ArraySizeException(String message) {
            super(message);
        }}
        public class ArrayChecker {
            public static void checkArray(String[][] array) throws ArraySizeException {
                if (array.length != 4) {
                    throw new ArraySizeException("Размер массива должен быть 4x4");
                }
                for (int i = 0; i < array.length; i++) {
                    if (array[i].length != 4) {
                        throw new ArraySizeException(
                                "Строка " + i + " имеет неверный размер. Ожидается 4 элемента."
                        );
                    }
                }
                System.out.println("Массив имеет корректный размер 4x4");
            }
        }
    public class Main{
        public static void main(String[] args) {
        String[][] correctArray = {
                {"1", "2", "3", "4"},
                {"10", "20", "30", "40"},
                {"100", "200", "300", "400"},
                {"1000", "2000", "3000", "4000"}
        };
        String [][] wrongArray = {
                {"1","2", "3", "4"},
                {"a","q", "f"}
        };
            try {
                ArrayChecker.checkArray(wrongArray);
            } catch (ArraySizeException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }

    }


}
