package commands;

import devices.TV;

public class TvSetVolumeCommand implements Command {
    private static final long serialVersionUID = 1L;
    private final TV device;
    private final int volume;

    public TvSetVolumeCommand(TV device, int volume) {
        this.device = device;
        this.volume = volume;
    }

    @Override
    public void execute() {
        device.setVolume(volume);
    }
}