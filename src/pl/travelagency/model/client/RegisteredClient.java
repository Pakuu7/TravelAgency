package pl.travelagency.model.client;

import java.util.ArrayList;
import java.util.List;

public class RegisteredClient extends Client{
    private int id;
    private List<ClientServiceRecord> serviceRecords = new ArrayList<>();

    public RegisteredClient(String firstName, String lastName, List<String> emailAddresses, String phoneNumber, int id) {
        super(firstName, lastName, emailAddresses, phoneNumber);
        this.id = id;
    }

    public void addServiceRecord(ClientServiceRecord record) {
        this.serviceRecords.add(record);
    }

    public int getId() {
        return id;
    }

    public List<ClientServiceRecord> getServiceRecords() {
        return serviceRecords;
    }

    @Override
    public String toString() {
        return "RegisteredClient{" +
                "id=" + id +
                ", serviceRecordsCount=" + serviceRecords.size() +
                '}';
    }
}
