package commands;

import devices.Hottub;

public class HottubJetsOnCommand implements Command {
    private static final long serialVersionUID = 1L;
    private final Hottub device;

    public HottubJetsOnCommand(Hottub device) {
        this.device = device;
    }

    @Override
    public void execute() {
        device.jetsOn();
    }
}