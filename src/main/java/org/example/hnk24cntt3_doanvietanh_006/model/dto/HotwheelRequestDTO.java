package org.example.hnk24cntt3_doanvietanh_006.model.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import lombok.Data;

import java.util.Collections;

@Data
public class HotwheelRequestDTO {
    @NotBlank(message = "Model is required")
    private String  model;
    @NotBlank(message = "Collection is required")
    private String collection;
    private Integer year;
    @NotBlank(message = "Condition is required")
    private Collections condition;

}
