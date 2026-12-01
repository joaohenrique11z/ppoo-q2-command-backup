package commands;

import devices.CeilingFan;

public class CeilingFanOffCommand implements Command {
    private static final long serialVersionUID = 1L;
    private final CeilingFan device;

    public CeilingFanOffCommand(CeilingFan device) {
        this.device = device;
    }

    @Override
    public void execute() {
        device.off();
    }
}