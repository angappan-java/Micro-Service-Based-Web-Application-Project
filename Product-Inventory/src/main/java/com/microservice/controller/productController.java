package com.microservice.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.microservice.model.Product;
import com.microservice.repository.productRepository;
import com.microservice.service.productService;

@RestController
@RequestMapping("/api/product")
public class productController {
	
	@Autowired
	private productService proservice;
	@Autowired
	private productRepository prorepo;
	
	@GetMapping("")
	public ResponseEntity<Page<Product>> getAll(@RequestParam(defaultValue="0",required=false)int page,
			                                    @RequestParam(defaultValue="5",required=false)int size,
			                                    @RequestParam(value="keyword",required=false)String keyword){
		try {
			Page<Product> product;
			Pageable pageable=PageRequest.of(page, size);
			if(keyword!=null && !keyword.isEmpty()) {
				product=prorepo.searchProduct(keyword, pageable);
			}else {
				product=prorepo.findAll(pageable);
			}
			return new ResponseEntity<>(product,HttpStatus.OK);
		}catch(Exception e) {
			System.out.println(e);
			return  ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}
	
	@PostMapping("")
	public ResponseEntity<Void> createProduct(@RequestBody Product product){
		try {
		     proservice.saveProduct(product);
		     return ResponseEntity.noContent().build();
		}catch(Exception ex) {
			System.out.println(ex);
		    return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);			
		}
		
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Void> editProduct(@PathVariable int id,@RequestBody Product product){
		try {
			proservice.updateProduct(id, product);
			return ResponseEntity.noContent().build();
		}catch(Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Product> getbyId(@PathVariable int id){
		try {
			Product product=proservice.getOneProduct(id);
			return new ResponseEntity<Product>(product,HttpStatus.OK);
		}catch(Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> delete(@PathVariable("id") int id){
		try {
			proservice.deleteProduct(id);
			return ResponseEntity.noContent().build();
		}catch(Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}
	
	

}
