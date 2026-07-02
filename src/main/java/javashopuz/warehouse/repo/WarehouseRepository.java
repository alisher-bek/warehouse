package javashopuz.warehouse.repo;

import javashopuz.warehouse.domain.Warehouse;
import javashopuz.warehouse.domain.WarehouseProductRelation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface WarehouseRepository extends JpaRepository<Warehouse,Integer> {
}
