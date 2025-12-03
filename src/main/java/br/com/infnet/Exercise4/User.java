package br.com.infnet.Exercise4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class User {

    private String name;
    private String email;
    private final List<Address> addresses = new ArrayList<>();

    public User(String name, String email) {
        this.name = name;
        this.email = email;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    // Encapsulamento da lista
    public void addAddress(Address address) {
        if (address == null) {
            throw new IllegalArgumentException("Address não pode ser nulo.");
        }
        addresses.add(address);
    }

    // Retorna lista imutável para evitar modificações externas
    public List<Address> getAddresses() {
        return Collections.unmodifiableList(addresses);
    }
}

