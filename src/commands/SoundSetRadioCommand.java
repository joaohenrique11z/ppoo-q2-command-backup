package commands;

import devices.Sound;

public class SoundSetRadioCommand implements Command {
    private static final long serialVersionUID = 1L;
    private final Sound device;

    public SoundSetRadioCommand(Sound device) {
        this.device = device;
    }

    @Override
    public void execute() {
        device.setRadio();
    }
}