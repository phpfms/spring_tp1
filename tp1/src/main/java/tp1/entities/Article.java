package tp1.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToOne; 
import jakarta.persistence.JoinColumn;

@Entity
public class Article {
    
    @Id @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;
	private String name;
	private String description;
    private String brand;
    private double price;
    
    @ManyToOne
    @JoinColumn(name = "category_id") 
    private Category category;

    public Article() {}

    public Article(String name, String brand, double price, String description, Category category) {
        this.name = name;
        this.brand = brand;
        this.price = price;
        this.description = description;
        this.category = category;
    }
    
    //Getter, setter, ToString()
    public long getId() {
 		return id;
 	}

 	public void setId(long id) {
 		this.id = id;
 	}

 	public String getName() {
 		return name;
 	}

 	public void setName(String name) {
 		this.name = name;
 	}

 	public String getBrand() {
 		return brand;
 	}

 	public void setBrand(String brand) {
 		this.brand = brand;
 	}
 	
 	public String getDescription() {
 		return description;
 	}
 	
 	public void setDescription(String description) {
 		this.description = description;
 	}

 	public double getPrice() {
 		return price;
 	}

 	public void setPrice(double price) {
 		this.price = price;
 	}
 	
 	@Override
 	public String toString() {
 	    return "[ID " + id + " ; article: " + name + " ; " + brand + " ; " + price + " ; " + description + "]";
 	}
 	
    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }
    
}