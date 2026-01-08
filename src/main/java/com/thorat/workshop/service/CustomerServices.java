package com.thorat.workshop.service;

import com.thorat.workshop.dto.CustomerDTO;
import com.thorat.workshop.exception.CustomerNotFoundException;

import java.util.List;
import java.util.UUID;

public interface CustomerServices {

    List<CustomerDTO> getAll();

    CustomerDTO getById(final UUID id) throws CustomerNotFoundException;

    CustomerDTO save(final CustomerDTO customerDTO);

    void delete(final UUID id);

}
