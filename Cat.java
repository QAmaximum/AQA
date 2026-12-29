public class Cat extends Animal {
    private static int catCount = 0;
    private boolean satiety = false;

    public Cat(String name) {
        super(name, 200, 0);
        catCount++;
    }

    public boolean isSatiety() {
        return satiety;
    }

    public void eat(Bowl bowl, int amount) {
        if (bowl.getFood() >= amount) {
            bowl.decreaseFood(amount);
            satiety = true;
            System.out.println(name + " покушал " + amount + " ед. и стал сытым.");
        } else {
            System.out.println(name + " не смог покушать: в миске недостаточно еды (нужно "
                    + amount + ", есть " + bowl.getFood() + ").");
        }
    }

    public static int getCatCount() {
        return catCount;
    }
}