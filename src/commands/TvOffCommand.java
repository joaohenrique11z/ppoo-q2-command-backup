package commands;

import devices.TV;

public class TvOffCommand implements Command {
    private static final long serialVersionUID = 1L;
    private final TV device;

    public TvOffCommand(TV device) {
        this.device = device;
    }

    @Override
    public void execute() {
        device.off();
    }
}