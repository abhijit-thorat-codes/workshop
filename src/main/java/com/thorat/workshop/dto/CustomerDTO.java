package com.thorat.workshop.dto;

import lombok.*;

import java.sql.Timestamp;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class CustomerDTO {

    private String name;
    private String phone;
    private String email;
    private String address;
    private String notes;
    private Timestamp createdAt;

}
