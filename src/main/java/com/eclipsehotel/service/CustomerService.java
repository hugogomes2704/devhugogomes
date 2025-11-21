package com.eclipsehotel.service;

import com.eclipsehotel.entity.Customer;
import com.eclipsehotel.repository.CustomerRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {
    private final CustomerRepository repository;
    private final Logger logger = LoggerFactory.getLogger(CustomerService.class);

    public CustomerService(CustomerRepository repository) {
        this.repository = repository;
    }

    @Cacheable("customers")
    public List<Customer> findAll() {
        logger.debug("Fetching all customers"); 
        return repository.findAll();
    }

    @Cacheable(value = "customers", key = "#id")
    public Optional<Customer> findById(Long id) {
        logger.debug("Fetching customer {}", id);
        return repository.findById(id);
    }

    @CacheEvict(value = "customers", allEntries = true)
    public Customer save(Customer customer) {
        logger.debug("Saving customer {}", customer.getName());
        return repository.save(customer);
    }

    @CacheEvict(value = "customers", allEntries = true)
    public void delete(Long id) {
        logger.debug("Deleting customer {}", id);
        repository.deleteById(id);
    }
}
