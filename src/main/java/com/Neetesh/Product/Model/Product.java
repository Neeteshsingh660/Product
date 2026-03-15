package com.Neetesh.Product.Model;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.Date;

@Entity
@Data
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "Product")
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    private String name;
    private String description;
    private String brand;

    private BigDecimal price;

    private String category;

    private Date releaseDate;

    private boolean productavailable;

    private int stockquantity;

    private String imageName;

    private String imageType;

    @JsonIgnore
    @Lob
    private byte[] imageData;
}