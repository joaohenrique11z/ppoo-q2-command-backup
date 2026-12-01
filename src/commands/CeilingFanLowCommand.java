package commands;

import devices.CeilingFan;

public class CeilingFanLowCommand implements Command {
    private static final long serialVersionUID = 1L;
    private final CeilingFan device;

    public CeilingFanLowCommand(CeilingFan device) {
        this.device = device;
    }

    @Override
    public void execute() {
        device.low();
    }
}