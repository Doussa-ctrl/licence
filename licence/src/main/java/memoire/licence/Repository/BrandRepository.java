package memoire.licence.Repository;



import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import memoire.licence.model.Brand;

public interface BrandRepository extends JpaRepository<Brand, Long> {
   List<Brand> findByActiveTrue();
List<Brand> findBySexNameNameAndActiveTrue(String sexName);
List<Brand>findBySexNameName(String sexName);
}
