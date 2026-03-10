import java.awt.*;

public class Saab95 extends Car implements Turboable {

    private boolean turboOn;


    
    public Saab95() {
        super(2, Color.red, 125, "Saab 95");
        this.turboOn = false;
        this.stopEngine();
    }
    @Override
    public void setTurboOn() {
	    this.turboOn = true;
    }
    @Override
    public void setTurboOff() {
	    this.turboOn = false;
    }

    @Override
    protected double speedFactor() {
        double turbo = 1;
        if (this.turboOn) turbo = 1.3;
        return this.getEnginePower() * 0.01 * turbo;
    }

  
}