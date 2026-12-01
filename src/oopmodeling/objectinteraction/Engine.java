package oopmodeling.objectinteraction;

/**
 * @author sergio
 * @crated 01/12/2026
 */
public class Engine {
    public int horsepower;

    private boolean isRunning = false;

    //behaviors or methods
   public void start(){
        isRunning = true;
    }

   public void stop(){
        isRunning = false;
    }
}
