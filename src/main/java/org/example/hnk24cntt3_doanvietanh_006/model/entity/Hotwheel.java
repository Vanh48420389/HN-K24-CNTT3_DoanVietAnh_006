package org.example.hnk24cntt3_doanvietanh_006.model.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "hotwheel")
public class Hotwheel {
    @Id
    @GeneratedValue (strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String model;
    @Column(nullable = false)
    private String collection;
    private Integer year;
    @Enumerated(EnumType.STRING)
    private Conditions condition;
    @Column(name = "is_deleted",nullable = false)
    private Boolean isDeleted = false;



}
