package com.prakash.test;

import com.prakash.dao.ProductDAO;
import com.prakash.dao.impl.ProductDAOImpl;
import com.prakash.entity.ProductEntity;

public class Main {

	public static void main(String[] args) {
		
		ProductDAO daoRef = new ProductDAOImpl();
		
		//create ProductEntity object
		
		/*
		 * ProductEntity entity = new ProductEntity();
		 * 
		 * entity.setProductName("angular Book"); 
		 * entity.setSku("BOOK-ISBN8523");
		 * entity.setDescription("Master angular"); 
		 * entity.setAvailable(Boolean.TRUE);
		 * entity.setUnitPrice(299.0); 
		 * entity.setUnitsInStock(9);
		 * 
		 * Integer id = daoRef.saveProduct(entity);
		 * System.out.println("The product is saved in Database with id: "+id);
		 */
		
		/*
		 * ProductEntity productEntity = daoRef.fetchProduct(1); if(productEntity !=
		 * null) { System.out.println(productEntity); }else {
		 * System.out.println("product entity is null"); }
		 */
		
//		System.out.println("product id: "+productEntity.getId());
//		System.out.println("product name: "+productEntity.getProductName());
		
		/*
		 * String message = daoRef.updateProductPriceAndStockById(1, 699.0, 27);
		 * System.out.println(message);
		 */
		
//		String message = daoRef.deleteProductById(2);
//		System.out.println(message);
		
//		daoRef.firstLevelCacheTest();
		
		daoRef.checkEntityStates();
		
	}
	
}
