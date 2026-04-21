package memoire.licence.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
 @Entity
public class Sex {
    @Id
    private String name; // Homme, Femme...
    public Sex(){}
    public Sex(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

}

