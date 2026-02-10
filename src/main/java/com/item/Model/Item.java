package com.item.Model;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class Item {

    private Long id;

    @NotBlank(message = "Name is required")
    private String name;

    @NotBlank(message = "Description is required")
    private String description;

}