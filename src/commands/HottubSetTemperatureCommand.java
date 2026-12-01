package commands;

import devices.Hottub;

public class HottubSetTemperatureCommand implements Command {
    private static final long serialVersionUID = 1L;
    private final Hottub device;
    private final int temperature;

    public HottubSetTemperatureCommand(Hottub device, int temperature) {
        this.device = device;
        this.temperature = temperature;
    }

    @Override
    public void execute() {
        device.setTemperature(temperature);
    }
}