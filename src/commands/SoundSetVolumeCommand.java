package commands;

import devices.Sound;

public class SoundSetVolumeCommand implements Command {
    private static final long serialVersionUID = 1L;
    private final Sound device;
    private final int volume;

    public SoundSetVolumeCommand(Sound device, int volume) {
        this.device = device;
        this.volume = volume;
    }

    @Override
    public void execute() {
        device.setVolume(volume);
    }
}