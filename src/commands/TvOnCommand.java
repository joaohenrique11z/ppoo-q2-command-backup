package commands;

import devices.TV;

public class TvOnCommand implements Command {
    private static final long serialVersionUID = 1L;
    private final TV device;

    public TvOnCommand(TV device) {
        this.device = device;
    }

    @Override
    public void execute() {
        device.on();
    }
}