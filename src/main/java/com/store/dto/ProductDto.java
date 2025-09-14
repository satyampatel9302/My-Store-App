package com.store.dto;

import java.util.List;

import org.springframework.web.multipart.MultipartFile;



public class ProductDto {


	    private Long id;
	    
	    private String productName;
	    
	    private double product_price;
	    
	    private Long categoryId;

	    private String productColour;
	    
	    private String productRam;
	    
	    private String productRom;
	    
	    private String productCamera;
	    
	    private String productProcessor;
	    
	    private String productBattery;
	    
	    private String product_otherDetails;
	
	    // File uploads
	    private MultipartFile primaryImage;
	    
	    private List<MultipartFile> productImages;

	    // ✅ for displaying product data (already stored images)
	    private String product_primaryImg;
	   
	    private List<String> productImgses;
	    
	    // getters & setters
	    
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
		public Long getCategoryId() {
			return categoryId;
		}
		public void setCategoryId(Long categoryId) {
			this.categoryId = categoryId;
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
		public MultipartFile getPrimaryImage() {
			return primaryImage;
		}
		public void setPrimaryImage(MultipartFile primaryImage) {
			this.primaryImage = primaryImage;
		}
		public List<MultipartFile> getProductImages() {
			return productImages;
		}
		public void setProductImages(List<MultipartFile> productImages) {
			this.productImages = productImages;
		}
		public String getProduct_primaryImg() {
			return product_primaryImg;
		}
		public void setProduct_primaryImg(String product_primaryImg) {
			this.product_primaryImg = product_primaryImg;
		}
		public List<String> getProductImgses() {
			return productImgses;
		}
		public void setProductImgses(List<String> productImgses) {
			this.productImgses = productImgses;
		}

	  
	    
	    
	    
	}

