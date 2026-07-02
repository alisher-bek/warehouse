package javashopuz.warehouse.domain;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity(name = "shop_product_relation")
public class ShopProductRelation {
    private static final String sequenceName = "shop_product_relation_id_seq";
    @Id
    @SequenceGenerator(name = sequenceName, sequenceName = sequenceName, allocationSize = 1)
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = sequenceName)
    private Integer id;

    @Column(name = "warehouse_id")
    private Integer warehouseId;

    @Column(name = "shop_id")
    private Integer shopId;
    @Column(name = "product_id")
    private Integer productId;
    @Column(name = "weight")
    private Integer weight;
    @Column(name = "count")
    private Integer count;
}
