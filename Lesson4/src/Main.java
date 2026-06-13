public class Main {
    public static void main(String[] args) {
        System.out.println("========================");
        System.out.println("Задание 1");
        System.out.println("========================");
        Dog dog1 = new Dog("Бобик");
        Dog dog2 = new Dog("Шарик");
        Cat cat1 = new Cat("Мурзик", 10);
        Cat cat2 = new Cat("Барсик", 15);
        Cat cat3 = new Cat("Рыжик", 25);
        dog1.run(125);
        dog1.swim(7);
        dog2.run(600);
        dog2.swim(15);
        cat1.run(100);
        cat1.swim(5);
        Bowl bowl = new Bowl(30);
        bowl.info();
        Cat[] cats = {cat1, cat2, cat3};
        for (Cat cat : cats) {
            cat.eat(bowl);
        }
        bowl.info();
        for (Cat cat : cats) {
            cat.info();
        }
        bowl.addFood(20);
        bowl.info();
        System.out.println("Создано животных: " + Animal.animalCount);
        System.out.println("Создано собак: " + Dog.dogCount);
        System.out.println("Создано котов: " + Cat.catCount);
        System.out.println("========================");
        System.out.println("Задание 2");
        System.out.println("========================");
        Shape[] shapes = {
                new Circle(5, "Красный", "Черный"),
                new Rectangle(4, 8, "Синий", "Белый"),
                new Triangle(3, 4, 5, "Зеленый", "Черный")
        };
        for (Shape shape : shapes) {
            System.out.println("------------------------");
            if (shape instanceof Circle) {
                System.out.println("Круг");
            } else if (shape instanceof Rectangle) {
                System.out.println("Прямоугольник");
            } else if (shape instanceof Triangle) {
                System.out.println("Треугольник");
            }
            System.out.printf("Периметр: %.2f%n", shape.perimeter());
            System.out.printf("Площадь: %.2f%n", shape.area());
            System.out.println("Цвет заливки: " + shape.fillColor());
            System.out.println("Цвет границы: " + shape.borderColor());

        }
    }
}