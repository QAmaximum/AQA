public class HW4 {
    public static void main(String[] args) {

        Dog benks = new Dog("Бэнкс");
        benks.run(300);
        benks.run(500);
        benks.swim(5);
        benks.swim(10);
        System.out.println();
        Cat kristi = new Cat("Кристи");
        kristi.run(150);
        kristi.run(250);
        kristi.swim(10);

        System.out.println("\nМиска и коты\n");
        Bowl bowl = new Bowl(10);
        Cat[] cats = {
                new Cat("Мурзик"),
                new Cat("Черныш"),
                new Cat("Рыжик")
        };

        for (Cat cat : cats) {
            cat.eat(bowl, 5);
        }

        System.out.println("\nИнформация о сытости котов:");
        for (Cat cat : cats) {
            System.out.println(cat.name + " — сытый: " + cat.isSatiety());
        }

        System.out.println("\nДобавляем еду в миску");
        bowl.addFood(20);

        for (Cat cat : cats) {
            if (!cat.isSatiety()) {
                cat.eat(bowl, 5);
            }
        }

        System.out.println("\nИтоговая сытость:");
        for (Cat cat : cats) {
            System.out.println(cat.name + " — сытый: " + cat.isSatiety());
        }

        System.out.println("\nВсего животных: " + Animal.getAnimalCount());
        System.out.println("Собак: " + Dog.getDogCount());
        System.out.println("Котов: " + Cat.getCatCount());
        System.out.println();

        Figures[] figures = {
                new Круг(5, "Красный", "Чёрный"),
                new Прямоугольник(4, 7, "Синий", "Белый"),
                new Треугольник(3, 4, 5, "Зелёный", "Серый")
        };

        for (Figures figure : figures) {
            figure.printInfo();
        }
    }
}

abstract class Animal {
    protected String name;
    protected int maxRun;
    protected int maxSwim;
    protected static int animalCount = 0;

    public Animal(String name, int maxRun, int maxSwim) {
        this.name = name;
        this.maxRun = maxRun;
        this.maxSwim = maxSwim;
        animalCount++;
    }

    public void run(int distance) {
        if (distance <= maxRun) {
            System.out.println(name + " пробежал " + distance + " м.");
        } else {
            System.out.println(name + " не может пробежать " + distance + " м. (максимум " + maxRun + " м.)");
        }
    }

    public void swim(int distance) {
        if (maxSwim == 0) {
            System.out.println(name + " не умеет плавать.");
        } else if (distance <= maxSwim) {
            System.out.println(name + " проплыл " + distance + " м.");
        } else {
            System.out.println(name + " не может проплыть " + distance + " м. (максимум " + maxSwim + " м.)");
        }
    }

    public static int getAnimalCount() {
        return animalCount;
    }
}

class Dog extends Animal {
    private static int dogCount = 0;

    public Dog(String name) {
        super(name, 500, 10);
        dogCount++;
    }

    public static int getDogCount() {
        return dogCount;
    }
}

class Cat extends Animal {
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

class Bowl {
    private int food;

    public Bowl(int food) {
        this.food = food;
    }

    public int getFood() {
        return food;
    }

    public void addFood(int amount) {
        if (amount > 0) {
            food += amount;
            System.out.println("В миску добавлено " + amount + " ед. Теперь в миске: " + food);
        }
    }

    public void decreaseFood(int amount) {
        if (amount <= food) {
            food -= amount;
        }
    }
}

interface Figures {
    double getPerimeter();
    double getArea();
    String getFillColor();
    String getBorderColor();

    default void printInfo() {
        System.out.println("Фигура: " + getClass().getSimpleName());
        System.out.println("Периметр: " + getPerimeter());
        System.out.println("Площадь:  " + getArea());
        System.out.println("Цвет фона: " + getFillColor());
        System.out.println("Цвет границы: " + getBorderColor());
        System.out.println();
    }
}

class Круг implements Figures {
    private double radius;
    private String fillColor;
    private String borderColor;

    public Круг(double radius, String fillColor, String borderColor) {
        this.radius = radius;
        this.fillColor = fillColor;
        this.borderColor = borderColor;
    }

    public double getPerimeter() {
        return 2 * Math.PI * radius;
    }

    public double getArea() {
        return Math.PI * radius * radius;
    }

    public String getFillColor() { return fillColor; }

    public String getBorderColor() { return borderColor; }
}

class Прямоугольник implements Figures {
    private double width;
    private double height;
    private String fillColor;
    private String borderColor;

    public Прямоугольник(double width, double height, String fillColor, String borderColor) {
        this.width = width;
        this.height = height;
        this.fillColor = fillColor;
        this.borderColor = borderColor;
    }

    public double getPerimeter() {
        return 2 * (width + height);
    }

    public double getArea() {
        return width * height;
    }

    public String getFillColor() { return fillColor; }

    public String getBorderColor() { return borderColor; }
}

class Треугольник implements Figures {
    private double a, b, c;
    private String fillColor;
    private String borderColor;

    public Треугольник(double a, double b, double c, String fillColor, String borderColor) {
        if (a + b <= c || a + c <= b || b + c <= a) {
            throw new IllegalArgumentException("Такого треугольника не существует");
        }
        this.a = a;
        this.b = b;
        this.c = c;
        this.fillColor = fillColor;
        this.borderColor = borderColor;
    }

    public double getPerimeter() {
        return a + b + c;
    }

    public double getArea() {
        double p = getPerimeter() / 2;
        return Math.sqrt(p * (p - a) * (p - b) * (p - c));
    }

    public String getFillColor() { return fillColor; }

    public String getBorderColor() { return borderColor; }
}