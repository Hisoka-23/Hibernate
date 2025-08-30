package com.prakash.dao;

import com.prakash.entity.ProductEntity;

public interface ProductDAO {

	Integer saveProduct(ProductEntity entity);
	
	ProductEntity fetchProduct(Integer id);
	
	String updateProductPriceAndStockById(Integer id, Double unitPrice, Integer unitsInStock);
	
	String deleteProductById(Integer id);
	
	void firstLevelCacheTest();
	
	void checkEntityStates();
	
}
