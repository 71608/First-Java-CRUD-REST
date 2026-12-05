package pl.vistula.crud.service;

import org.springframework.stereotype.Service;
import pl.vistula.crud.exception.CustomerNotFoundException;
import pl.vistula.crud.model.Customer;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

/**
 * Business logic + data storage.
 * Data is kept in memory (a Map), so it is reset when the app restarts.
 * Every part of the app (REST API, web page) uses THIS one service,
 * so they all operate on the same data.
 */
@Service
public class CustomerService {

    private final Map<Long, Customer> customers = new ConcurrentHashMap<>();
    private final AtomicLong nextId = new AtomicLong(1);

    public CustomerService() {
        // sample data so GET returns something right after start
        create(new Customer(null, "John", "Smith", "john.smith@example.com"));
        create(new Customer(null, "Anna", "Kowalska", "anna.kowalska@example.com"));
        create(new Customer(null, "John", "Nowak", "john.nowak@example.com"));
    }

    public List<Customer> findAll() {
        return new ArrayList<>(customers.values());
    }

    public Customer findById(Long id) {
        Customer customer = customers.get(id);
        if (customer == null) {
            throw new CustomerNotFoundException(id);
        }
        return customer;
    }

    /** Case-insensitive search in first name OR last name. */
    public List<Customer> findByName(String name) {
        String query = name.toLowerCase();
        return customers.values().stream()
                .filter(c -> c.getFirstName().toLowerCase().contains(query)
                        || c.getLastName().toLowerCase().contains(query))
                .toList();
    }

    public Customer create(Customer customer) {
        long id = nextId.getAndIncrement();
        customer.setId(id);
        customers.put(id, customer);
        return customer;
    }

    public Customer update(Long id, Customer data) {
        Customer existing = findById(id); // throws 404 if missing
        existing.setFirstName(data.getFirstName());
        existing.setLastName(data.getLastName());
        existing.setEmail(data.getEmail());
        return existing;
    }

    public void delete(Long id) {
        if (customers.remove(id) == null) {
            throw new CustomerNotFoundException(id);
        }
    }

    public int count() {
        return customers.size();
    }
}
