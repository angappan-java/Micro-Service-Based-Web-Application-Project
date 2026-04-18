package com.microservice.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.microservice.model.Product;

@Repository
public interface productRepository extends JpaRepository<Product,Integer>{
     
	@Query(nativeQuery=true,value="select * from product_details where ("
			+ "CAST(product_id as varchar(50)) like concat('%',:keyword,'%') or "
			+ "CAST(quantity as varchar(50)) like concat('%',:keyword,'%') or "
			+ "CAST(price as varchar(50)) like concat('%',:keyword,'%') or "
			+ "Lower(product_name) like lower(concat('%',:keyword,'%')))")
	public Page<Product> searchProduct(@Param("keyword")String keyword,Pageable pageable);
}
