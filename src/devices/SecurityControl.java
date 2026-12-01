package devices;

import java.io.Serializable;

public class SecurityControl implements Serializable {
    private static final long serialVersionUID = 1L;

    public void arm() { System.out.println("[SecurityControl] Alarme armado"); }
    public void disarm() { System.out.println("[SecurityControl] Alarme desarmado"); }
}
