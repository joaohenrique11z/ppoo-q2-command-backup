package commands;

import devices.Sound;

public class SoundOnCommand implements Command {
    private static final long serialVersionUID = 1L;
    private final Sound device;

    public SoundOnCommand(Sound device) {
        this.device = device;
    }

    @Override
    public void execute() {
        device.on();
    }
}