package test;

import base.KafkaTestBase;
import org.apache.kafka.clients.consumer.ConsumerRecord;
import org.apache.kafka.clients.consumer.ConsumerRecords;
import org.junit.jupiter.api.Test;
import utils.KafkaTestConsumer;
import utils.KafkaTestProducer;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class KafkaIntegrationTest extends KafkaTestBase {

    @Test
    void testKafkaMessageFlow() {
        String topic = "test-topic";

        KafkaTestProducer producer = new KafkaTestProducer(bootstrapServers());
        KafkaTestConsumer consumer = new KafkaTestConsumer(bootstrapServers(), "test-group");

        producer.send(topic, "key1", "hello kafka");

        ConsumerRecords<String, String> records = consumer.consume(topic);

        ConsumerRecord<String, String> record = records.iterator().next();
        assertEquals("hello kafka", record.value());

        producer.close();
        consumer.close();
    }
}

