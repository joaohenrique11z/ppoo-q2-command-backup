package commands;

import devices.TV;

public class TvSetChannelCommand implements Command {
    private static final long serialVersionUID = 1L;
    private final TV device;
    private final int channel;

    public TvSetChannelCommand(TV device, int channel) {
        this.device = device;
        this.channel = channel;
    }

    @Override
    public void execute() {
        device.setInputChannel(channel);
    }
}