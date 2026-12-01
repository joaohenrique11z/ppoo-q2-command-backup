package commands;

import devices.Sound;

public class SoundSetCdCommand implements Command {
    private static final long serialVersionUID = 1L;
    private final Sound device;

    public SoundSetCdCommand(Sound device) {
        this.device = device;
    }

    @Override
    public void execute() {
        device.setCd();
    }
}