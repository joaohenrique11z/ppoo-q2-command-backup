package commands;

import devices.Light;

public class LightOnCommand implements Command {
    private static final long serialVersionUID = 1L;
    private final Light device;

    public LightOnCommand(Light device) {
        this.device = device;
    }

    @Override
    public void execute() {
        device.on();
    }
}