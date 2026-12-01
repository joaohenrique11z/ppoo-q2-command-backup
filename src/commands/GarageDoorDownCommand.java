package commands;

import devices.GarageDoor;

public class GarageDoorDownCommand implements Command {
    private static final long serialVersionUID = 1L;
    private final GarageDoor device;

    public GarageDoorDownCommand(GarageDoor device) {
        this.device = device;
    }

    @Override
    public void execute() {
        device.down();
    }
}