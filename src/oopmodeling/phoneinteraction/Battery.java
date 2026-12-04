package oopmodeling.phoneinteraction;

/**
 * @author sergio
 * @created 03/12/2026
 */
public class Battery {
    public int capacity; // en mAh
    private boolean isCharging = false;

    public Battery(int capacity, boolean isCharging) {
        this.capacity = capacity;
        this.isCharging = isCharging;
    }

    //behaviors or methods
    public void startCharging() {
        this.isCharging = true;
        System.out.println("The battery is charging");
    }

    public void stopCharging() {
        this.isCharging = false;
        System.out.println("The battery stopped charging");
    }

    public boolean isCharging() {
        return isCharging;
    }
}
