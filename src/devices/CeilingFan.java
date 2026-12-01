package devices;

import java.io.Serializable;

public class CeilingFan implements Serializable {
    private static final long serialVersionUID = 1L;
    public static final int HIGH = 3;
    public static final int MEDIUM = 2;
    public static final int LOW = 1;
    public static final int OFF = 0;

    private int speed = OFF;

    public void high() {
        speed = HIGH;
        System.out.println("[CeilingFan] Velocidade ALTA (" + speed + ")");
    }
    public void medium() {
        speed = MEDIUM;
        System.out.println("[CeilingFan] Velocidade MEDIA (" + speed + ")");
    }
    public void low() {
        speed = LOW;
        System.out.println("[CeilingFan] Velocidade BAIXA (" + speed + ")");
    }
    public void off() {
        speed = OFF;
        System.out.println("[CeilingFan] Ventilador desligado (" + speed + ")");
    }
    public int getSpeed() {
        return speed;
    }
}
