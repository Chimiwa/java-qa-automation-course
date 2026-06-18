 class MyArraySizeException extends Exception {
        public MyArraySizeException(String message) {
            super(message);
        }}
 class MyArrayDataException extends Exception {
     public MyArrayDataException(String message) {
         super(message);
     }}
        class ArrayChecker {
            static void checkArray(String name, String[][] array)
                    throws MyArraySizeException {
                if (array.length != 4) {
                    throw new MyArraySizeException("Размер массива " + name + " должен быть 4x4");
                }
                for (int i = 0; i < array.length; i++) {
                    if (array[i].length != 4) {
                        throw new MyArraySizeException
                                ("Строка " + i + " имеет неверный размер. Ожидается 4 элемента в массиве" + name);
                    }
                }
                System.out.println("Массив " + name +  " имеет корректный размер 4x4");
            }

            static int sumArray(String name, String[][] array)
                    throws MyArraySizeException, MyArrayDataException {
                checkArray(name, array);
                int sum = 0;
                for (int a = 0; a < array.length; a++) {
                    for (int b = 0; b < array[a].length; b++) {
                        try {
                            sum += Integer.parseInt(array[a][b]);
                        } catch (NumberFormatException e) {
                            throw new MyArrayDataException(
                                    "Неверные данные в ячейке [" + a + "][" + b +
                                            "]: \"" + array[a][b] + "\"");
                        }
                    }
                }

                return sum;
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
            String[][] dataArray = {
                    {"1", "2", "3", "4"},
                    {"10", "20", "30", "40"},
                    {"qwerty", "200", "300", "400"},
                    {"1000", "2000", "3000", "4000"}};
        System.out.println("Задание 1: Размер массива");
            try {
                ArrayChecker.checkArray("wrongArray", wrongArray);
            } catch (MyArraySizeException e) {
                System.out.println("Ошибка: " + e.getMessage());
            }
            System.out.println("_________________________________________");
            System.out.println("Задание 2: Сумма массива");
            try {
                int result = ArrayChecker.sumArray("dataArray", dataArray);
                System.out.println("Сумма элементов = " + result);
            } catch (MyArraySizeException e) {
                System.out.println("Ошибка размера: " + e.getMessage());
            } catch (MyArrayDataException e) {
                System.out.println("Ошибка данных: " + e.getMessage());
            }
            System.out.println("_________________________________________");
            System.out.println("Задание 3: ArrayIndexOutOfBoundsException");
            try {
                int[] numbers = {1, 2, 3, 4};
                System.out.println(numbers[10]);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Поймано исключение ArrayIndexOutOfBoundsException");
                System.out.println("Сообщение: " + e.getMessage());
            }

    }



}
