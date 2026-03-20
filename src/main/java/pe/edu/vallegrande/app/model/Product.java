package pe.edu.vallegrande.app.model;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.relational.core.mapping.Column;
import org.springframework.data.relational.core.mapping.Table;

@Data
@Table(name = "product")
public class Product {

    @Id
    @Column(value = "id")
    private Long id;

    @Column(value = "code")
    private String code;

    @Column(value = "name")
    private String name;

    @Column(value = "description")
    private String description;

    @Column(value = "category")
    private String category;

    @Column(value = "unit")
    private String unit;

    @Column(value = "price")
    private Double price;

    @Column(value = "stock")
    private Integer stock;

    @Column(value = "state")
    private String state;

}
