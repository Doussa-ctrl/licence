package memoire.licence.model;



import java.math.BigDecimal;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;



   @Entity
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    public void setId(Long id) {
        this.id = id;
    }

    private String name;
   private BigDecimal price;
    private int stock;

    @ManyToOne
    @JoinColumn(name = "brand_id")
    private Brand brand;
  

   private String file3D="NULL";

private String img;

private String description;


private String imgcata;
    

   

   

    public Product() {}

    public Long getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public BigDecimal getPrice() {
        return price;
    }

    public void setPrice(BigDecimal price2) {
        this.price = price2;
    }

    public int getStock() {
        return stock;
    }

    public void setStock(int stock) {
        this.stock = stock;
    }

    public Brand getBrand() {
        return brand;
    }

    public void setBrand(Brand brand) {
        this.brand = brand;
    }
  
     public String getFile3D() {
    return file3D;
}

   public void setFile3D(String file3d) {
    file3D = file3d;
   }
   public String getDescription() {
    return description;
}

public void setDescription(String description) {
    this.description = description;
}
public String getImg() {
    return img;
}

public void setImg(String img) {
    this.img = img;
}
 public String getImgcata() {
    return imgcata;
}

public void setImgcata(String imgcata) {
    this.imgcata = imgcata;
}
  private boolean active = true;

  public boolean isActive() {
    return active;
  }

  public void setActive(boolean active) {
    this.active = active;
  }

}