package commands;

import devices.GarageDoor;

public class GarageDoorStopCommand implements Command {
    private static final long serialVersionUID = 1L;
    private final GarageDoor device;

    public GarageDoorStopCommand(GarageDoor device) {
        this.device = device;
    }

    @Override
    public void execute() {
        device.stop();
    }
}