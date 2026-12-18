public class Instructor {

    private final String name;
    private double cost;

   public Instructor(String name, double cost) {
        this.name = name;
        this.cost = cost;
    }

   public String getName() {
       return name;
   }
    public double getCost() {
        return cost;
    }

   public void setCost(double cost) {
        if (cost < 0) {
            throw new IllegalArgumentException("Стоимость не может быть отрицательной");
        }
        this.cost = cost;
    }
}