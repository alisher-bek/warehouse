package javashopuz.warehouse.repo;

import javashopuz.warehouse.domain.Product;
import javashopuz.warehouse.domain.ShopProductRelation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepository extends JpaRepository<Product,Integer> {
}
