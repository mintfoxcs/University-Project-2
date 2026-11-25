package org.uob.a2.gameobjects;
import org.uob.a2.simulation.Tickable;

public abstract class Machine extends GameObject implements Tickable {

    private boolean machineStatus;

    public Machine(String name, String description) {
        super(name, description);
        machineStatus = false;       
    }

    public boolean isOn() {
        return machineStatus;
    }

    public void setMachineStatus(boolean machineStatus) {
        this.machineStatus = machineStatus;
    }

    public void toggle() {
        this.machineStatus = !machineStatus;
    }
}
