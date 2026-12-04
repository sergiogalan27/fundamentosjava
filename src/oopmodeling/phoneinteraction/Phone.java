package oopmodeling.phoneinteraction;

/**
 * @author sergio
 * @created 03/12/2026
 */
public class Phone {
    //The phone HAS a battery
    private Battery battery;
    private String brand;

    //constructor
    public Phone(Battery battery, String brand) {
        this.battery = battery;
        this.brand = brand;
    }

    //methods
    void plugCharger() {
        battery.startCharging();
    }

    //Implement the method of unplugging the charger
    void unplugCharger() {
        battery.stopCharging();
    }
}
