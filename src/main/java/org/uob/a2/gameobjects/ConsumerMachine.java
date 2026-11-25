package org.uob.a2.gameobjects;
import org.uob.a2.simulation.Consumer;
import java.util.HashMap;

public class ConsumerMachine extends Machine implements Consumer {
    private int consumerAmount;
    private String consumerResource;

    //Constructor
    public ConsumerMachine(String name, String description, int consumerAmount, String consumerResource) {
        super(name,description);
        this.consumerAmount = consumerAmount;
        this.consumerResource = consumerResource;
    }

    @Override
    public String tick(HashMap<String, Integer> resources) {
        if(!isOn()) {
            return "MACHINE IS TURNED OFF.";
        }
        else {
            int current = resources.getOrDefault(consumerResource, 0);
            if(current < consumerAmount) {
                return "INSUFFICIENT RESOURCES.";
            }
            else {
               resources.put(consumerResource, current - consumerAmount);
            return "MACHINE USED. YOU USED " + consumerAmount + " OF " + consumerResource; 
            }
        }
    }

    public String getConsumerResource() {
        return consumerResource;
    }

    public int getConsumerAmount() {
        return consumerAmount;
    }
}