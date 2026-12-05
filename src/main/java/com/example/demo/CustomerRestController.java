package com.example.demo;

import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/customers")
public class CustomerRestController {

    private final CustomerRepository repository;

    public CustomerRestController(CustomerRepository repository) {
        this.repository = repository;
    }

    // GET /api/customers  and  GET /api/customers?name=John
    @GetMapping
    public List<Customer> getAll(@RequestParam(required = false) String name) {
        if (name == null || name.isBlank()) {
            return repository.findAll();
        }
        return repository
                .findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(name, name);
    }

    // GET /api/customers/5
    @GetMapping("/{id}")
    public ResponseEntity<Customer> getById(@PathVariable Long id) {
        return repository.findById(id)
                .map(ResponseEntity::ok)                    // 200
                .orElse(ResponseEntity.notFound().build()); // 404
    }

    // POST /api/customers
    @PostMapping
    public ResponseEntity<Customer> create(@Valid @RequestBody Customer customer) {
        customer.setId(null); // always create a NEW record
        Customer saved = repository.save(customer);
        return ResponseEntity
                .created(URI.create("/api/customers/" + saved.getId())) // 201
                .body(saved);
    }

    // PUT /api/customers/5
    @PutMapping("/{id}")
    public ResponseEntity<Customer> update(@PathVariable Long id,
                                           @Valid @RequestBody Customer data) {
        return repository.findById(id)
                .map(existing -> {
                    existing.setFirstName(data.getFirstName());
                    existing.setLastName(data.getLastName());
                    existing.setEmail(data.getEmail());
                    return ResponseEntity.ok(repository.save(existing)); // 200
                })
                .orElse(ResponseEntity.notFound().build());              // 404
    }

    // DELETE /api/customers/5
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!repository.existsById(id)) {
            return ResponseEntity.notFound().build();   // 404
        }
        repository.deleteById(id);
        return ResponseEntity.noContent().build();      // 204
    }
}