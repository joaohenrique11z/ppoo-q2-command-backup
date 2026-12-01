package commands;

import devices.GarageDoor;

public class GarageDoorUpCommand implements Command {
    private static final long serialVersionUID = 1L;
    private final GarageDoor device;

    public GarageDoorUpCommand(GarageDoor device) {
        this.device = device;
    }

    @Override
    public void execute() {
        device.up();
    }
}