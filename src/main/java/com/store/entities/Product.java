package com.store.entities;

import java.util.ArrayList;
import java.util.List;

import jakarta.persistence.CollectionTable;
import jakarta.persistence.Column;
import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;

@Entity
@Table (name = "product")
public class Product {

	@Id
	@GeneratedValue (strategy = GenerationType.IDENTITY)
	@Column(name = "product_id")
	private Long id;
	
	@Column (name = "product_name")
	private String productName;
	
	@Column (name = "product_price")
	private double product_price;
	
	@ManyToOne(fetch = FetchType.LAZY)
	@JoinColumn(name ="category_id" , referencedColumnName ="category_id")
	private Category category;
	
	@Column (name = "product_colour")
	private String productColour;
	
	@Column (name = "product_ram")
	private String productRam;
	
	@Column (name = "product_rom")
	private String productRom;
	
	@Column (name = "product_camera")
	private String productCamera;
	
	@Column (name = "product_processor")
	private String productProcessor;
	
	@Column (name = "product_battery")
	private String productBattery;
	
	@Column (name = "product_otherdetails")
	private String product_otherDetails;
	
	@Column (name = "product_primaryimg")
	private String product_primaryImg;
	
    @ElementCollection
    @CollectionTable(
            name = "product_images",
            joinColumns = @JoinColumn(name = "product_id")
    )
    @Column(name = "image_path")
    private List<String> productImages = new ArrayList<>();
    
    
    
    @ManyToOne
    @JoinColumn(name = "admin_id")
    private Admin admin;

    
    
	public Admin getAdmin() {
		return admin;
	}

	public void setAdmin(Admin admin) {
		this.admin = admin;
	}

	public Long getId() {
		return id;
	}

	public void setId(Long id) {
		this.id = id;
	}

	public String getProductName() {
		return productName;
	}

	public void setProductName(String productName) {
		this.productName = productName;
	}

	public double getProduct_price() {
		return product_price;
	}

	public void setProduct_price(double product_price) {
		this.product_price = product_price;
	}

	public Category getCategory() {
		return category;
	}

	public void setCategory(Category category) {
		this.category = category;
	}

	public String getProductColour() {
		return productColour;
	}

	public void setProductColour(String productColour) {
		this.productColour = productColour;
	}

	public String getProductRam() {
		return productRam;
	}

	public void setProductRam(String productRam) {
		this.productRam = productRam;
	}

	public String getProductRom() {
		return productRom;
	}

	public void setProductRom(String productRom) {
		this.productRom = productRom;
	}

	public String getProductCamera() {
		return productCamera;
	}

	public void setProductCamera(String productCamera) {
		this.productCamera = productCamera;
	}

	public String getProductProcessor() {
		return productProcessor;
	}

	public void setProductProcessor(String productProcessor) {
		this.productProcessor = productProcessor;
	}

	public String getProductBattery() {
		return productBattery;
	}

	public void setProductBattery(String productBattery) {
		this.productBattery = productBattery;
	}

	public String getProduct_otherDetails() {
		return product_otherDetails;
	}

	public void setProduct_otherDetails(String product_otherDetails) {
		this.product_otherDetails = product_otherDetails;
	}

	public String getProduct_primaryImg() {
		return product_primaryImg;
	}

	public void setProduct_primaryImg(String product_primaryImg) {
		this.product_primaryImg = product_primaryImg;
	}

	public List<String> getProductImages() {
		return productImages;
	}

	public void setProductImages(List<String> productImages) {
		this.productImages = productImages;
	}

	public Product(Long id, String productName, double product_price, Category category, String productColour,
			String productRam, String productRom, String productCamera, String productProcessor, String productBattery,
			String product_otherDetails, String product_primaryImg, List<String> productImages) {
		
		this.id = id;
		this.productName = productName;
		this.product_price = product_price;
		this.category = category;
		this.productColour = productColour;
		this.productRam = productRam;
		this.productRom = productRom;
		this.productCamera = productCamera;
		this.productProcessor = productProcessor;
		this.productBattery = productBattery;
		this.product_otherDetails = product_otherDetails;
		this.product_primaryImg = product_primaryImg;
		this.productImages = productImages;
	}

	public Product() {
		
		// TODO Auto-generated constructor stub
	}
	
	
}
