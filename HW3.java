public class HW3 {
    public static void main(String[] args) {
        Product phone = new Product("Iphone 22 DUO", "2026-25-12", "Apple", "USA", 500000.0, false);
        phone.product();

        Product[] productsArray = new Product[5];
        productsArray[0] = new Product("Samsung S25 Ultra", "01.02.2025", "Samsung Corp.", "Korea", 5599, true);
        productsArray[1] = new Product("Iphone 11 pro", "2026-31-12", "Apple", "USA", 50000, false);
        productsArray[2] = new Product("Motorola", "1999-05-13", "Motodora", "Japan",2000, false);
        productsArray[3] = new Product("TeslaPhone","2028-03-11", "Tesla", "USA",1200,true);
        productsArray[4] = new Product("Google Pixel", "2014-05-12", "Google", "USA", 1500, false);

        Park park = new Park();
        Park.Attraction wheelsky = park.new Attraction("Колесо обозрения", "11:00-22:00", 300.0);
        Park.Attraction usamount = park.new Attraction("Американские горки", "11:00-22:00", 500.0);
        Park.Attraction mars = park.new Attraction("Марс", "11:00-22:00", 400.0);
        wheelsky.pin();
        usamount.pin();
        mars.pin();
    }

    public static class Product {
        private String name;
        private String productDate;
        private String maker;
        private String country;
        private double price;
        private boolean reserved;

        public Product(String name, String productDate, String maker, String country, double price, boolean reserved) {
            this.name = name;
            this.productDate = productDate;
            this.maker = maker;
            this.country = country;
            this.price = price;
            this.reserved = reserved;
        }

        public void product() {
            System.out.println();
            System.out.println("Название: " + name);
            System.out.println("Дата производства: " + productDate);
            System.out.println("Производитель: " + maker);
            System.out.println("Страна происхождения: " + country);
            System.out.println("Цена: " + price);
            System.out.println("Забронировано покупаетелем: " + reserved);
        }
    }

    public static class Park {
        public class Attraction {
            private String name;
            private String timeWork;
            private double price;

            public Attraction(String name, String timeWork, double price) {
                this.name = name;
                this.timeWork = timeWork;
                this.price = price;
            }
            public void pin() {
                System.out.println();
                System.out.println("Аттракцион: " + name);
                System.out.println("Время работы: " + timeWork);
                System.out.println("Стоимость: " + price);
            }
        }
    }
}