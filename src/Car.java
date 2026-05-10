public class Car extends Vehicle {

    String model;

    public Car(String brand, int year, String model) {

        super(brand, year);

        this.model = model;
    }

    public void printInfo(){
        System.out.println(brand);
        System.out.println(year);
        System.out.println(model);
    }
}