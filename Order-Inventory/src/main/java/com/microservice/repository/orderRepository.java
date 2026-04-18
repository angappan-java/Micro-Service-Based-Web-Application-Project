package com.microservice.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.microservice.model.Order;

@Repository
public interface orderRepository  extends JpaRepository<Order,Integer>{

	 @Query(nativeQuery=true,value="select * from orders_details where ("
	 		+ "CAST(order_id as varchar(50)) like concat('%',:keyword,'%') or "
	 		+ "CAST(product_id as varchar(50)) like concat('%',:keyword,'%') or "
	 		+ "CAST(quantity as varchar(50)) like concat('%',:keyword,'%') or "
	 		+ "CAST(price as varchar(50)) like concat('%',:keyword,'%') or "
	 		+ "CAST(total_price as varchar(50)) like concat('%',:keyword,'%'))")
	  public Page<Order> searchOrder(@Param("keyword")String keyword,Pageable pagebale);
	  
	
}
