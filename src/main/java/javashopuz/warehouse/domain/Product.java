package javashopuz.warehouse.domain;

import jakarta.persistence.*;
import javashopuz.warehouse.model.ProductType;
import lombok.Data;

@Data
@Entity(name = "product")
public class Product {
    private static final String sequenceName = "product_id_seq";
    @Id
    @SequenceGenerator(name = sequenceName, sequenceName = sequenceName, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = sequenceName)
    private Integer id;

    @Column(name = "name", length = 50, nullable = false)
    private String name;

    @Column(name = "type")
    private ProductType type;

    @Column(name = "is_active")
    private Boolean isActive;
}
