package commands;

import devices.SecurityControl;

public class SecurityArmCommand implements Command {
    private static final long serialVersionUID = 1L;
    private final SecurityControl device;

    public SecurityArmCommand(SecurityControl device) {
        this.device = device;
    }

    @Override
    public void execute() {
        device.arm();
    }
}