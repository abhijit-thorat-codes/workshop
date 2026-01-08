package com.thorat.workshop.service;

import com.thorat.workshop.dto.CustomerDTO;
import com.thorat.workshop.entities.Customer;
import com.thorat.workshop.exception.CustomerNotFoundException;
import com.thorat.workshop.repo.CustomerRepo;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

@Service
public class CustomerServicesImpl implements CustomerServices{

    private final CustomerRepo customerRepo;

    public CustomerServicesImpl(CustomerRepo customerRepo) {
        this.customerRepo = customerRepo;
    }

    @Override
    public List<CustomerDTO> getAll() {
        List<Customer> customers = customerRepo.findAll();
        List<CustomerDTO> result = new ArrayList<>();
        for(Customer customer:customers){
            result.add(toDTO(customer));
        }
        return result;
    }

    @Override
    public CustomerDTO getById(UUID id) throws CustomerNotFoundException {
        Optional<Customer> customer = customerRepo.findById(id);
        if(customer.isPresent()){
            return toDTO(customer.get());
        }
        throw new CustomerNotFoundException("Customer not found with ID: " + id);
    }

    @Override
    public CustomerDTO save(CustomerDTO customerDTO) {
        return toDTO(customerRepo.save(toEntity(customerDTO)));
    }

    @Override
    public void delete(UUID id) {
        Optional<Customer> customerToDelete = customerRepo.findById(id);
        customerToDelete.ifPresent(customerRepo::delete);
    }

    //Utility methods

    protected CustomerDTO toDTO(final Customer customer){
        return CustomerDTO.builder()
                .name(customer.getName())
                .phone(customer.getPhone())
                .email(customer.getEmail())
                .notes(customer.getNotes())
                .address(customer.getAddress())
                .createdAt(customer.getCreatedAt())
                .build();
    }

    protected Customer toEntity(final CustomerDTO customerDTO){
        return Customer.builder()
                .name(customerDTO.getName())
                .phone(customerDTO.getPhone())
                .email(customerDTO.getEmail())
                .address(customerDTO.getAddress())
                .notes(customerDTO.getNotes())
                .createdAt(customerDTO.getCreatedAt())
                .build();
    }
}
