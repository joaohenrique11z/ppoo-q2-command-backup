package commands;

import devices.CeilingFan;

public class CeilingFanMediumCommand implements Command {
    private static final long serialVersionUID = 1L;
    private final CeilingFan device;

    public CeilingFanMediumCommand(CeilingFan device) {
        this.device = device;
    }

    @Override
    public void execute() {
        device.medium();
    }
}