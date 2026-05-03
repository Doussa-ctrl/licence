package memoire.licence.Repository;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import jakarta.persistence.LockModeType;
import memoire.licence.model.Product;
public interface ProductRepository extends JpaRepository<Product, Long> {
 List<Product>  findByBrand_Id(Long brandId);
  List<Product> findByImgIsNull();
   List<Product> findByImgIsNotNull();

   List<Product> findByBrand_IdAndImgIsNotNull(Long brandId);
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<Product> findWithLockById(Long id);
}

