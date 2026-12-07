package org.uob.a2.gameobjects;
import org.uob.a2.simulation.Producer;
import java.util.HashMap;

public class ProducerMachine extends Machine implements Producer {
    private int producerAmount;
    private String producerResource;

    //Constructor
    public ProducerMachine(String name, String description, int producerAmount, String producerResource) {
        super(name,description);
        this.producerAmount = producerAmount;
        this.producerResource = producerResource;
    }

    @Override
    public String tick(HashMap<String, Integer> resources) {
        if(!isOn()) {
            return " ";
        }
        else {
            int current = resources.getOrDefault(producerResource, 0);
            resources.put(producerResource, current + producerAmount);
            return getName() + " USED. YOU MADE " + producerAmount + " " + producerResource;
        }
    }

    //getter methods
    public String getProducerResource() {
        return producerResource;
    }

    public int getProducerAmount() {
        return producerAmount;
    }
}