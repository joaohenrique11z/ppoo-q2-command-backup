package commands;

import devices.Hottub;

public class HottubCirculateCommand implements Command {
    private static final long serialVersionUID = 1L;
    private final Hottub device;

    public HottubCirculateCommand(Hottub device) {
        this.device = device;
    }

    @Override
    public void execute() {
        device.circulate();
    }
}