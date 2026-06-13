public class Cat extends Animal {
    public static int catCount = 0;
    private int appetite;
    private boolean satiety;
    public Cat(String name, int appetite) {
        super(name);
        this.name = name;
        this.appetite = appetite;
        this.satiety = false;
        catCount++;
    }
    @Override
    public void run(int distance) {
        if (distance <= 200) {
            System.out.println(name + " пробежал " + distance + " м.");
        } else {
            System.out.println(name + " не смог пробежать " + distance + " м.");
        }
    }
    @Override
    public void swim(int distance) {
        System.out.println(name + " не умеет плавать.");
    }
    public void eat(Bowl bowl) {

        if (bowl.getFood() >= appetite) {
            bowl.decreaseFood(appetite);
            satiety = true;
            System.out.println(name + " покушал.");
        } else {
            System.out.println(name + " не смог покушать. Недостаточно еды.");
        }

    }
    public void info() {
        System.out.println(name + " сытость: " + satiety);
    }
}