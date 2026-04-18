package com.microservice.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import com.microservice.model.Order;
import com.microservice.repository.orderRepository;

@Service
public class orderService {
	
	@Autowired
	private orderRepository orderrepo;
	
	
	
	
	
	public void saveOrder(Order order) {
		orderrepo.save(order);
	}
	
	public void updateOrder(Integer orderId,Order order) {
		Optional<Order> Optord=orderrepo.findById(orderId);
		if(Optord.isPresent()) {
			Order ord=Optord.get();
			ord.setProductId(order.getProductId());
			ord.setQuantity(order.getQuantity());
			ord.setPrice(order.getPrice());
			ord.setTotalPrice(order.getQuantity()*order.getPrice());
			
			orderrepo.save(ord);
		}
	}
	
	public Order getOrder(Integer id) {
		Optional<Order> Optord=orderrepo.findById(id);
		if(Optord.isPresent()) {
			Order ord=Optord.get();
			return ord;
		}else {
			throw new RuntimeException("["+id+"] This Order Id Is Not Found...");
		}
	}
	
	public List<Order> getall(){
		return orderrepo.findAll();
	}
	
	public void deleteOrder(Integer id) {
		Optional<Order> Optord=orderrepo.findById(id);
		if(Optord.isPresent()) {
			Order ord=Optord.get();
			orderrepo.delete(ord);
		}
	}
	

}
