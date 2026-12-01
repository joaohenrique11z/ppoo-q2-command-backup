package commands;

import devices.SecurityControl;

public class SecurityDisarmCommand implements Command {
    private static final long serialVersionUID = 1L;
    private final SecurityControl device;

    public SecurityDisarmCommand(SecurityControl device) {
        this.device = device;
    }

    @Override
    public void execute() {
        device.disarm();
    }
}