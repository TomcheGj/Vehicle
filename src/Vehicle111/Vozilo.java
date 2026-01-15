package Vehicle111;

public class Vozilo {

    int maxSpeed;
    int wheels;
    String color;
    double fuelCapacity;

    void horn() {
        System.out.println("Beep!");
    }
}

class MyClass {
    public static void main(String[] args) {
        Vozilo v1 = new Vozilo();
        Vozilo v2 = new Vozilo();
        Vozilo v3 = new Vozilo();
        Vozilo v4 = new Vozilo();

        v1.color = "red";
        v2.horn();
        v3.maxSpeed = 130;
        v4.wheels = 4;
        
    }
}
