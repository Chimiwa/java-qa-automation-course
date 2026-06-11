class Product {
    private String name;
    private String date;
    private String company;
    private String country;
    private int price;
    private boolean booked;
    public Product(String name, String date, String company, String country, int price, boolean booked) {
        this.name = name;
        this.date = date;
        this.company = company;
        this.country = country;
        this.price = price;
        this.booked = booked;
    }
    public void printInfo() {
        System.out.println("Название: " + name);
        System.out.println("Дата: " + date);
        System.out.println("Производитель: " + company);
        System.out.println("Страна: " + country);
        System.out.println("Цена: " + price);
        System.out.println("Забронирован: " + booked);
        System.out.println();
    }
}
class Park {
    public class Attraction {
        private String name;
        private String time;
        private int price;
        public Attraction(String name, String time, int price) {
            this.name = name;
            this.time = time;
            this.price = price;
        }
        public void show() {
            System.out.println("Аттракцион: " + name);
            System.out.println("Время работы: " + time);
            System.out.println("Стоимость: " + price);
            System.out.println();
        }
    }
}
public class Main {
    public static void main(String[] args) {
        Product[] productsArray = new Product[5];
        productsArray[0] = new Product("Samsung S25 Ultra", "01.02.2025", "Samsung", "Korea", 5599, true);
        productsArray[1] = new Product("iPhone 16", "10.09.2024", "Apple", "USA", 6200, false);
        productsArray[2] = new Product("Xiaomi 15", "15.01.2025", "Xiaomi", "China", 4200, true);
        productsArray[3] = new Product("Honor Magic 7", "20.03.2025", "Honor", "China", 3900, false);
        productsArray[4] = new Product("Pixel 9", "05.11.2024", "Google", "USA", 5100, true);
        for (int i = 0; i < productsArray.length; i++) {
            productsArray[i].printInfo();
        }
        Park park = new Park();
        Park.Attraction a1 = park.new Attraction("Колесо обозрения", "10:00-22:00", 500);
        Park.Attraction a2 = park.new Attraction("Американские горки", "09:00-21:00", 700);
        Park.Attraction a3 = park.new Attraction("Автодром", "11:00-20:00", 400);
        a1.show();
        a2.show();
        a3.show();
    }
}