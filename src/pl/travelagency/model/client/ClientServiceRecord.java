package pl.travelagency.model.client;

import pl.travelagency.model.employee.ConsumerServiceEmployee;

import java.time.LocalDate;

public class ClientServiceRecord {
    private RegisteredClient client;
    private ConsumerServiceEmployee consumer;
    private LocalDate date;

    public ClientServiceRecord(RegisteredClient client, ConsumerServiceEmployee consumer, LocalDate date) {
        if (client == null) {
            throw new IllegalArgumentException("Client cannot be null");
        }

        if (consumer == null) {
            throw new IllegalArgumentException("Consumer cannot be null");
        }

        this.client = client;
        this.consumer = consumer;
        this.date = date;
        client.addServiceRecord(this);
        consumer.addServiceRecord(this);
    }

    public RegisteredClient getClient() {
        return client;
    }

    public ConsumerServiceEmployee getConsumer() {
        return consumer;
    }

    public LocalDate getDate() {
        return date;
    }

    @Override
    public String toString() {
        return "ClientServiceRecord{" +
                "client=" + client +
                ", consumer=" + consumer +
                ", date=" + date +
                '}';
    }
}
