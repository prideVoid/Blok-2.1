    public class SkiPass {

        private String name;
        private double basePrice;
        private final String tariff;
        private Instructor appliedOption = null;

        public SkiPass(String name, double basePrice, String tariff) {
            this.name = name;
            this.basePrice = basePrice;
            this.tariff = tariff;
        }

        public SkiPass(String name, double basePrice) {
            this(name, basePrice, "1day");
        }
        public String getName() {
            return name;
        }

        public void setName(String name) {
            this.name = name;
        }

        public double getBasePrice() {
            return basePrice;
        }

        public void setBasePrice(double basePrice) {
            if (basePrice < 0) {
                throw new IllegalArgumentException("Базовая цена не может быть отрицательной");
            }
            this.basePrice = basePrice;
        }


        public String getTariff() {
            return tariff;
        }
        public Instructor getAppliedOption() {
            return appliedOption;
        }

        //ПРОВЕРКИ
        public double calculateFinalPrice() {

            double coefficient = switch (tariff) {
                // Тариф 1 коэф 1.0   0%
                case "1day" -> 1.0;
                // Тариф 3 коэф 2.4  +140%
                case "3days" -> 2.4;
                // Тариф m коэф 0.8  −20%.
                case "morning" -> 0.8;

                default -> throw new IllegalArgumentException("Неизвестный тариф: " + tariff);
            };
            return basePrice * coefficient;
        }


        public double calculateFinalPrice(Instructor instructor) {
            this.appliedOption = instructor;
            return calculateFinalPrice() + instructor.getCost();
        }


       public double hireInstructor(Instructor instructor, int hours) {
            if (hours <= 0) {
                throw new IllegalArgumentException("Количество часов должно быть больше 0");
            }
            this.appliedOption = instructor;
           return calculateFinalPrice() + instructor.getCost() * hours;
        }
    }
