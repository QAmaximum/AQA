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

        Figure[] figures = {
                new Circle(5, "Красный", "Чёрный"),
                new Rectangle(4, 7, "Синий", "Белый"),
                new Triangle(3, 4, 5, "Зелёный", "Серый")
        };

        for (Figure figure : figures) {
            figure.printInfo();
        }
    }
}