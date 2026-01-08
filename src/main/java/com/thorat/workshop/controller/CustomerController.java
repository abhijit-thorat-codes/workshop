package com.thorat.workshop.controller;

import com.thorat.workshop.dto.CustomerDTO;
import com.thorat.workshop.service.CustomerServices;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/customer/v1")
public class CustomerController {

    private final CustomerServices customerServices;

    public CustomerController(CustomerServices customerServices){
        this.customerServices = customerServices;
    }

    @GetMapping("/")
    public ResponseEntity<List<CustomerDTO>> getAll(){
        return ResponseEntity.ok().body(customerServices.getAll());
    }

    @GetMapping("/get")
    public ResponseEntity<CustomerDTO> getById(@RequestParam final UUID id){
        return ResponseEntity.ok(customerServices.getById(id));
    }

    @PostMapping("/add")
    public ResponseEntity<CustomerDTO> add(@RequestBody final CustomerDTO customerDTO){
        return ResponseEntity.ok().body(customerServices.save(customerDTO));
    }

    @DeleteMapping("/delete")
    public ResponseEntity<Void> delete(@RequestParam UUID id){
        customerServices.delete(id);
        return ResponseEntity.noContent().build();
    }

}
