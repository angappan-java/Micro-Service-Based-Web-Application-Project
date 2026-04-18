package com.microservice.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.microservice.model.Product;
import com.microservice.repository.productRepository;

@Service
public class productService {
	
	@Autowired
	private productRepository prorepo;
	
	public void saveProduct(Product product) {
		prorepo.save(product);
	}
	
	public void updateProduct(Integer productId,Product product) {
		
		Optional<Product> Optprd=prorepo.findById(productId);
		if(Optprd.isPresent()) {
			Product pro=Optprd.get();
			pro.setProductName(product.getProductName());
			pro.setQuantity(product.getQuantity());
			pro.setPrice(product.getPrice());
			
			prorepo.save(pro);
		}
	}
	
	public List<Product> getAllProduct(){
		return prorepo.findAll();
	}
	
	public void deleteProduct(Integer productId) {
		Optional<Product> Optprd=prorepo.findById(productId);
		if(Optprd.isPresent()) {
			Product product=Optprd.get();
			prorepo.delete(product);
		}			
	}
	
	public Product getOneProduct(Integer productId) {
		Optional<Product> Optprd=prorepo.findById(productId);
		if(Optprd.isPresent()) {
			Product product=Optprd.get();
			return product;
		}else {
			throw new RuntimeException("["+productId+"] This Product Id Is Not Found...");
		}
	}
	

}
