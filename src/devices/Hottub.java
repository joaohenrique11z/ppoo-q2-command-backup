package devices;

import java.io.Serializable;

public class Hottub implements Serializable {
    private static final long serialVersionUID = 1L;
    private int temperature;

    public void circulate() { System.out.println("[Hottub] Circulacao de agua ativada"); }
    public void jetsOn() { System.out.println("[Hottub] Jatos ligados"); }
    public void jetsOff() { System.out.println("[Hottub] Jatos desligados"); }
    public void setTemperature(int temperature) {
        this.temperature = temperature;
        System.out.println("[Hottub] Temperatura ajustada para " + this.temperature + "C");
    }
}
