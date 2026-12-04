package oopmodeling.phoneinteraction;

/**
 * @author sergio
 * @created 03/12/2026
 */
public class Main {
    public static void main(String[] args) {
        Battery battery = new Battery(5000, false);
        Phone phone = new Phone(battery, "Samsung");
        System.out.println(battery.isCharging()); // false
        phone.plugCharger();
        System.out.println(battery.isCharging()); // true
        phone.unplugCharger();
        System.out.println(battery.isCharging()); // false
    }
}
