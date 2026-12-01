package commands;

import devices.CeilingFan;

public class CeilingFanHighCommand implements Command {
    private static final long serialVersionUID = 1L;
    private final CeilingFan device;

    public CeilingFanHighCommand(CeilingFan device) {
        this.device = device;
    }

    @Override
    public void execute() {
        device.high();
    }
}