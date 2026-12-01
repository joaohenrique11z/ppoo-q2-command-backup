package commands;

import devices.Sound;

public class SoundOffCommand implements Command {
    private static final long serialVersionUID = 1L;
    private final Sound device;

    public SoundOffCommand(Sound device) {
        this.device = device;
    }

    @Override
    public void execute() {
        device.off();
    }
}