package com.thorat.workshop.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.sql.Timestamp;
import java.util.UUID;

@Entity
@Data
@Table(name="customers", schema = "wrksp")
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Customer {

    @Id
    @GeneratedValue
    @Column(columnDefinition = "uuid")
    private UUID id;

    @Column(nullable=false)
    private String name;

    @Column(nullable=false)
    private String phone;

    @Column()
    private String email;

    @Column()
    private String address;

    @Column()
    private String notes;

    @Column()
    private Timestamp createdAt;

}
