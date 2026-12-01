package commands;

import devices.Hottub;

public class HottubJetsOffCommand implements Command {
    private static final long serialVersionUID = 1L;
    private final Hottub device;

    public HottubJetsOffCommand(Hottub device) {
        this.device = device;
    }

    @Override
    public void execute() {
        device.jetsOff();
    }
}