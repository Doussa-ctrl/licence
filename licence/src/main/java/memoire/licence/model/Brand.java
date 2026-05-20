package memoire.licence.model;

import java.util.List;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
@Entity
public class Brand {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
public Long getId() {
        return id;
    }
public Brand(){}
    public Brand(Long id, String name, Sex sexName) {
        this.id = id;
        this.name = name;
        this.sexName = sexName;
    }


    private String name;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    @ManyToOne
    @JoinColumn(name = "sex_name")
    private Sex sexName;

    public Sex getSexName() {
        return sexName;
    }

    public void setSexName(Sex sexName) {
        this.sexName = sexName;
    }
    private boolean active = true;
    public boolean isActive() {
        return active;
    }
    public void setActive(boolean active) {
        this.active = active;
    }
     @OneToMany(mappedBy = "brand")
    private List<Product> products;
     public List<Product> getProducts() {
         return products;
     }
     public void setProducts(List<Product> products) {
         this.products = products;
     }

}
