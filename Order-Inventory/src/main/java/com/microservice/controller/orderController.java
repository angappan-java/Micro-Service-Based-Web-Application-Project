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

import com.microservice.model.Order;
import com.microservice.repository.orderRepository;
import com.microservice.service.orderService;

@RestController
@RequestMapping("/api/order")
public class orderController {
	
	@Autowired
	private orderService ordservice;
	@Autowired
	private orderRepository orderrepo;
	
	@GetMapping("")
	public ResponseEntity<Page<Order>> getall(@RequestParam(defaultValue="0",required=false)int page,
			                                 @RequestParam(defaultValue="5",required=false)int size,
			                                 @RequestParam(value="keyword",required=false)String keyword){
		try {
			Page<Order> order;
			Pageable pageable=PageRequest.of(page, size);
			if(keyword!=null && !keyword.isEmpty()) {
				order=orderrepo.searchOrder(keyword,pageable);
			}else {
				order=orderrepo.findAll(pageable);
			}
			return new ResponseEntity<>(order,HttpStatus.OK);
		}catch(Exception e) {
			System.out.println(e);
			return  ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
		
	}
	
	@PostMapping("")
	public ResponseEntity<Void> createOrder(@RequestBody Order order){
		try {
			ordservice.saveOrder(order);
			return ResponseEntity.noContent().build();
		}catch(Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Order> viewOrder(@PathVariable Integer id){
		try {
			Order order=ordservice.getOrder(id);
			return new ResponseEntity<>(order,HttpStatus.OK);
		}catch(Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}
	
	@PutMapping("/{id}")
	public ResponseEntity<Void> editOrder(@PathVariable("id") Integer id,@RequestBody Order order){
		try {
			ordservice.updateOrder(id, order);
			return ResponseEntity.noContent().build();
		}catch(Exception e) {
			e.printStackTrace();
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}
	
	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteOrder(@PathVariable Integer id){
		try {
			ordservice.deleteOrder(id);
			return ResponseEntity.noContent().build();
		}catch(Exception e) {
			return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
		}
	}
	
}
