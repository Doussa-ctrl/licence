package memoire.licence.Repository;
import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Lock;

import jakarta.persistence.LockModeType;
import memoire.licence.model.Product;
public interface ProductRepository extends JpaRepository<Product, Long> {
 List<Product>  findByBrand_Id(Long brandId);
  List<Product> findByImgIsNull();
  

   List<Product> findByBrand_IdAndImgIsNotNull(Long brandId);
    @Lock(LockModeType.PESSIMISTIC_WRITE)
    Optional<Product> findWithLockById(Long id);
    List<Product> findByPriceLessThanEqual(BigDecimal price);
 List<Product> findByBrand_SexName_Name(String sexName);
 List<Product> findByPriceGreaterThanEqual(BigDecimal price);
List<Product> findByActiveTrue();
List<Product> findByBrand_IdAndActiveTrue(Long brandId);
List<Product> findByBrand_ActiveTrueAndActiveTrue();
   List<Product>findByImgIsNotNullAndActiveTrue();
List<Product>findByActiveTrueAndBrand_ActiveTrue();
List<Product>findByBrand_IdAndActiveTrueAndBrand_ActiveTrue(Long brandId);
List<Product> findByImgIsNotNullAndActiveTrueAndBrand_ActiveTrue();

List<Product> findByImgIsNullAndActiveTrueAndBrand_ActiveTrue();
List<Product>findByActiveTrueAndBrand_ActiveTrueAndImgIsNull();

List<Product> findByBrand_IdAndActiveTrueAndBrand_ActiveTrueAndImgIsNotNull(Long brandId);
List<Product>findByActiveTrueAndBrand_ActiveTrueAndImgIsNotNull();
List<Product> findByBrand_SexName_NameAndActiveTrueAndBrand_ActiveTrueAndImgIsNotNull(String sex);
 List<Product> findByActiveTrueAndImgIsNotNull();

    // 🔹 حسب البراند
    List<Product> findByBrand_IdAndActiveTrueAndImgIsNotNull(Long brandId);

    // 🔹 حسب الجنس
    List<Product> findByBrand_SexName_NameAndActiveTrueAndImgIsNotNull(String sexName);

    // 🔥 حسب الجنس + البراند (أقوى فلتر)
    List<Product> findByBrand_SexName_NameAndBrand_IdAndActiveTrueAndImgIsNotNull(
            String sexName, Long brandId);
         List<Product> findByPriceGreaterThanEqualAndActiveTrue(BigDecimal price);

List<Product> findByPriceLessThanEqualAndActiveTrue(BigDecimal price);}



