public class SkiResort {
    //заказ
    private static int totalOrdersCount = 0;
    //выручка
    private static double totalRevenue = 0.0;

    //возвращает число заказов и выручку
        public static int getTotalOrdersCount() {
        return totalOrdersCount;
    }
    public static double getTotalRevenue() {
        return totalRevenue;
    }

    // регистрация заказов
    public static void registerOrder(double amount) {
        totalOrdersCount++;
        totalRevenue += amount;
    }

    public static void printGlobalStats() {
        System.out.println("           ОТЧЁТ");
        System.out.println("Всего заказов: " + totalOrdersCount);
        System.out.printf("Общая выручка: %.2f руб.%n", totalRevenue);
    }

            static void main(String[] args) {

        Instructor instructor = new Instructor("Vasya", 1000.0);

        SkiPass pass1 = new SkiPass("Day Pass", 3000.0, "1day");
        SkiPass pass2 = new SkiPass("Three-Day Pass", 3000.0, "3days");
        SkiPass pass3 = new SkiPass("Morning Pass", 2000.0);

        double price1 = pass1.calculateFinalPrice();
        System.out.printf("Pass1 (%s, тариф %s) без тренера: %.2f руб.%n",
                pass1.getName(), pass1.getTariff(), price1);
        SkiResort.registerOrder(price1);

        double price2 = pass2.calculateFinalPrice(instructor);
        System.out.printf("Pass2 (%s, тариф %s) с тренером: %.2f руб.%n",
                pass2.getName(), pass2.getTariff(), price2);
        SkiResort.registerOrder(price2);

        double price3 = pass3.hireInstructor(instructor, 3);
         System.out.printf("Pass3 (%s, тариф %s) + тренер на 3 часа: %.2f руб.%n",
                pass3.getName(), pass3.getTariff(), price3);
        SkiResort.registerOrder(price3);



       SkiResort.printGlobalStats();
    }
}