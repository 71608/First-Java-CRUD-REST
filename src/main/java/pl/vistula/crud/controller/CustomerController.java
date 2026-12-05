package pl.vistula.crud.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import pl.vistula.crud.model.Customer;
import pl.vistula.crud.service.CustomerService;

import java.net.URI;
import java.util.List;

/**
 * REST API for customers. All paths start with /api/customers.
 * The controller only handles HTTP; the logic lives in CustomerService.
 */
@RestController
@RequestMapping("/api/customers")
public class CustomerController {

    private final CustomerService service;

    // constructor injection - Spring passes the CustomerService bean here
    public CustomerController(CustomerService service) {
        this.service = service;
    }

    // GET /api/customers            -> 200 + all customers
    // GET /api/customers?name=John  -> 200 + filtered customers
    @GetMapping
    public List<Customer> getAll(@RequestParam(required = false) String name) {
        if (name != null && !name.isBlank()) {
            return service.findByName(name);
        }
        return service.findAll();
    }

    // GET /api/customers/{id} -> 200, or 404 if not found
    @GetMapping("/{id}")
    public Customer getById(@PathVariable Long id) {
        return service.findById(id);
    }

    // POST /api/customers -> 201 Created + Location header
    @PostMapping
    public ResponseEntity<Customer> create(@Valid @RequestBody Customer customer) {
        Customer created = service.create(customer);
        return ResponseEntity
                .created(URI.create("/api/customers/" + created.getId()))
                .body(created);
    }

    // PUT /api/customers/{id} -> 200, 400 if invalid, 404 if not found
    @PutMapping("/{id}")
    public Customer update(@PathVariable Long id, @Valid @RequestBody Customer customer) {
        return service.update(id, customer);
    }

    // DELETE /api/customers/{id} -> 204 No Content, or 404
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void delete(@PathVariable Long id) {
        service.delete(id);
    }
}
