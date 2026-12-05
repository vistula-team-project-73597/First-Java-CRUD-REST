package com.example.crudwithvaadin;

import java.net.URI;
import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.server.ResponseStatusException;

@RestController
@RequestMapping("/api/customers")
public class CustomerRestController {

	private final CustomerRepository customers;

	public CustomerRestController(CustomerRepository customers) {
		this.customers = customers;
	}

	@GetMapping
	public List<Customer> list(@RequestParam(defaultValue = "") String name) {
		String search = name.strip();
		if (search.isEmpty()) {
			return customers.findAll();
		}
		return customers.findByFirstNameContainingIgnoreCaseOrLastNameContainingIgnoreCase(search, search);
	}

	@GetMapping("/{id}")
	public Customer get(@PathVariable Long id) {
		return findCustomer(id);
	}

	@PostMapping
	public ResponseEntity<Customer> create(@RequestBody CustomerInput input) {
		Customer customer = customers.save(new Customer(input.firstName(), input.lastName()));
		URI location = URI.create("/api/customers/" + customer.getId());
		return ResponseEntity.created(location).body(customer);
	}

	@PutMapping("/{id}")
	@Transactional
	public Customer update(@PathVariable Long id, @RequestBody CustomerInput input) {
		Customer customer = findCustomer(id);
		customer.setFirstName(input.firstName());
		customer.setLastName(input.lastName());
		return customers.save(customer);
	}

	@DeleteMapping("/{id}")
	@ResponseStatus(HttpStatus.NO_CONTENT)
	@Transactional
	public void delete(@PathVariable Long id) {
		customers.delete(findCustomer(id));
	}

	private Customer findCustomer(Long id) {
		return customers.findById(id)
				.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Customer not found"));
	}
}
