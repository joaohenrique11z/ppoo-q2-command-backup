package commands;

import devices.Sound;

public class SoundSetDvdCommand implements Command {
    private static final long serialVersionUID = 1L;
    private final Sound device;

    public SoundSetDvdCommand(Sound device) {
        this.device = device;
    }

    @Override
    public void execute() {
        device.setDvd();
    }
}