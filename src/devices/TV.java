package devices;

import java.io.Serializable;

public class TV implements Serializable {
    private static final long serialVersionUID = 1L;
    private int channel;
    private int volume;

    public void on() { System.out.println("[TV] TV ligada"); }
    public void off() { System.out.println("[TV] TV desligada"); }
    public void setInputChannel(int channel) {
        this.channel = channel;
        System.out.println("[TV] Canal definido para " + this.channel);
    }
    public void setVolume(int volume) {
        this.volume = volume;
        System.out.println("[TV] Volume definido para " + this.volume);
    }
}
