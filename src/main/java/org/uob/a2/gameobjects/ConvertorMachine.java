package org.uob.a2.gameobjects;
import org.uob.a2.simulation.Producer;
import org.uob.a2.simulation.Consumer;
import java.util.HashMap;

public class ConvertorMachine extends Machine implements Producer, Consumer {
    private int producerAmount;
    private String producerResource;
    private int consumerAmount;
    private String consumerResource;

    //Constructor
    public ConvertorMachine(String name, String description, int producerAmount, String producerResource, int consumerAmount, String consumerResource) {
        super(name,description);
        this.producerAmount = producerAmount;
        this.producerResource = producerResource;
        this.consumerAmount = consumerAmount;
        this.consumerResource = consumerResource;
    }

    @Override
    public String tick(HashMap<String, Integer > resources) {
        if(!isOn()) {
            return "MACHINE IS TURNED OFF.";
        }
        else {
            int currentConsumer = resources.getOrDefault(consumerResource, 0);
            int currentProducer = resources.getOrDefault(producerResource, 0);
            if(currentConsumer < consumerAmount) {
                return "INSUFFICIENT RESOURCES.";
            }
            else {
                resources.put(producerResource, currentProducer + producerAmount);
                resources.put(consumerResource, currentConsumer - consumerAmount);
                return "MACHINE USED. YOU USED " + consumerAmount + " OF " + consumerResource + " AND MADE " + producerAmount + " OF " + producerResource;
            }
        }
    }
    
    public String getProducerResource() {
        return producerResource;
    }

    public int getProducerAmount() {
        return producerAmount;
    }

    public String getConsumerResource() {
        return consumerResource;
    }

    public int getConsumerAmount() {
        return consumerAmount;
    }
}