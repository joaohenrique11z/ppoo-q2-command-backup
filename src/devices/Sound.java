package devices;

import java.io.Serializable;

public class Sound implements Serializable {
    private static final long serialVersionUID = 1L;
    private int volume;

    public void on() { System.out.println("[Sound] Som ligado"); }
    public void off() { System.out.println("[Sound] Som desligado"); }
    public void setCd() { System.out.println("[Sound] Modo CD selecionado"); }
    public void setDvd() { System.out.println("[Sound] Modo DVD selecionado"); }
    public void setRadio() { System.out.println("[Sound] Modo Radio selecionado"); }
    public void setVolume(int volume) {
        this.volume = volume;
        System.out.println("[Sound] Volume ajustado para " + this.volume);
    }
}
