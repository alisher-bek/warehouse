package javashopuz.warehouse.domain;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity(name = "shop")
public class Shop {
    private static final String sequenceName = "shop_id_seq";
    @Id
    @SequenceGenerator(name = sequenceName, sequenceName = sequenceName, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = sequenceName)
    private Integer id;

    @Column(name = "name")
    private String name;

    @Column(name = "address")
    private String address;
}
