package commands;

import devices.Light;

public class LightOffCommand implements Command {
    private static final long serialVersionUID = 1L;
    private final Light device;

    public LightOffCommand(Light device) {
        this.device = device;
    }

    @Override
    public void execute() {
        device.off();
    }
}