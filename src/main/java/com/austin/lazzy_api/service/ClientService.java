package com.austin.lazzy_api.service;
import org.springframework.stereotype.Service;

import com.austin.lazzy_api.entity.Client;
import com.austin.lazzy_api.entity.dto.ClientDto;
import java.util.ArrayList;
import java.util.List;

@Service
public class ClientService {

   private List<Client> clients = new ArrayList<>(); // Simulated in-memory storage

   public Client saveClient(ClientDto clientDto) {
        Client client = new Client();
        client.setName(clientDto.name());
        client.setProduct(clientDto.product());
        client.setCreatedAt(clientDto.createdAt());
        client.setPaymentMethod(clientDto.paymentMethod());
        clients.add(client);
        return client;
    }

    public ClientDto getClientById(Long id) {
        // Simulate fetching a client from a database
        Client client = new Client();
        client.setId(id);
        client.setName("John Doe");
        client.setProduct("Product A");
        client.setCreatedAt(java.time.LocalDateTime.now());
        client.setPaymentMethod("Credit Card");

        return new ClientDto(client.getName(), client.getProduct(), client.getCreatedAt(), client.getPaymentMethod());
    }

    public Client updateClient(Long id, ClientDto clientDto) {
        // Simulate updating a client in a database
        Client client = new Client();
        client.setId(id);
        client.setName(clientDto.name());
        client.setProduct(clientDto.product());
        client.setCreatedAt(clientDto.createdAt());
        client.setPaymentMethod(clientDto.paymentMethod());
        return client;
    }

    public boolean deleteById(Long id) {
        return clients.removeIf(client -> client.getId().equals(id));
    }

}
