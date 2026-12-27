package tech.smartboot.mqtt.plugin.cluster;

import tech.smartboot.mqtt.broker.spec.BrokerTopic;
import tech.smartboot.mqtt.broker.spec.Message;

public class ClusterMessage {
    private final BrokerTopic topic;
    private final Message message;

    public ClusterMessage(BrokerTopic topic, Message message) {
        this.topic = topic;
        this.message = message;
    }

    public BrokerTopic getTopic() {
        return topic;
    }

    public Message getMessage() {
        return message;
    }
}
