package memoire.licence.Repository;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import memoire.licence.model.Product;
public interface ProductRepository extends JpaRepository<Product, Long> {
 List<Product>  findByBrand_Id(Long brandId);
  List<Product> findByImgIsNull();
   List<Product> findByImgIsNotNull();

   
}

