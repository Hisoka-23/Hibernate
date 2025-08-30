package com.prakash.dao.impl;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;

import com.prakash.dao.ProductDAO;
import com.prakash.entity.ProductEntity;
import com.prakash.util.HibernateUtils;

public class ProductDAOImpl implements ProductDAO {

	@Override
	public Integer saveProduct(ProductEntity entity) {
		
		SessionFactory sessionFactory = HibernateUtils.createSessionFactory();
		
		Session session = sessionFactory.openSession();
		
		Transaction t = session.beginTransaction();
		
		Integer id = (Integer) session.save(entity);
		
		t.commit();
		
		session.close();
		
		return id;
	}

	@Override
	public ProductEntity fetchProduct(Integer id) {

		SessionFactory sessionFactory = HibernateUtils.createSessionFactory();
		
		Session session = sessionFactory.openSession();
		
		//load()/get() method can be used to fetch an entity from Database.
		
		ProductEntity productEntity = session.get(ProductEntity.class, id);
		
		session.close();
		
		return productEntity;
	}

	@Override
	public String updateProductPriceAndStockById(Integer id, Double unitPrice, Integer unitsInStock) {
		
		SessionFactory sessionFactory = HibernateUtils.createSessionFactory();
		
		Session session = sessionFactory.openSession();
		
		String message = "";
		
		//Here object is loaded from db
		ProductEntity productEntity = session.get(ProductEntity.class, id);
		
		if(productEntity != null) {
			Transaction t = session.beginTransaction();
			//here we are update
			productEntity.setUnitPrice(unitPrice);
			productEntity.setUnitsInStock(unitsInStock);
			t.commit();
			message = "Product is updated with id : "+id;
		} else {
			message = "Product with id : "+ id +"Doesn't Exst!!";
		}
		
		session.close();
		
		return message;
	}

	@Override
	public String deleteProductById(Integer id) {

		SessionFactory sessionFactory = HibernateUtils.createSessionFactory();
		
		Session session = sessionFactory.openSession();
		
		String message = "";
		
		//here object is Loaded from db
		ProductEntity productEntity = session.get(ProductEntity.class, id);
		if(productEntity != null) {
			Transaction t = session.beginTransaction();
			session.delete(productEntity);
			t.commit();
			message = "Product with id is delete";
		} else {
			message = "Product with id: "+id+" Doesn't exit!!";
		}
		
		session.close();
		
		return message;
	}

	@Override
	public void firstLevelCacheTest() {

		SessionFactory sessionFactory = HibernateUtils.createSessionFactory();
		
		Session session1 = sessionFactory.openSession();
		
		//Here object is Loaded from db
		ProductEntity productEntity1 = session1.get(ProductEntity.class, 1);
		
		//Evicing an object from cache
		session1.evict(productEntity1);
		
		//Here object is loaded from cache
		ProductEntity productEntity2 = session1.get(ProductEntity.class, 1);
		
		Session session2 = sessionFactory.openSession();
		
		//Here object is Loaded from db
		ProductEntity productEntity3 = session2.get(ProductEntity.class, 1);
		
		session1.close();
		sessionFactory.close();
		
	}
	
	@Override
	public void checkEntityStates() {
		
		//HERE We are creating a new Entity
		//Now The entity will be in Transient state
		//Transient state means, entity is newly created and not
		//Yet associated with hibernate session(persistence context)
		 ProductEntity entity = new ProductEntity(); 
		 entity.setProductName("Learn Gateway"); 
		 entity.setSku("BOOK-ISBN66775");
		 entity.setDescription("Learn Gateway"); 
		 entity.setAvailable(Boolean.TRUE);
		 entity.setUnitPrice(499.0); 
		 entity.setUnitsInStock(3);
		 
		 
		 SessionFactory sessionFactory=HibernateUtils.createSessionFactory();
		 Session session = sessionFactory.openSession();
		 
		 Transaction tx = session.beginTransaction();
		 
		 //Here the entity is moved to persistent state
		 //Persistent state means, the entity has got association
		 //with hibernate session(Persistence context)
		 session.persist(entity);
		 tx.commit();
		 
		 session.clear();
		 
		 //Here the entity is moved to detached state
		 //Detached state means, the entity has Dis-associated
		 //With hibernate session(Persistence context)
		 //so the change are not written back to database
		 entity.setUnitsInStock(9);
		 
		 Transaction tx2 = session.beginTransaction();
		 //Here the Entity is moved back from detached state
		 //to persistent state. so the changes are written
		 //back to the database.
		 session.merge(entity);
		 tx2.commit();
		 
		 session.close();
		 sessionFactory.close();
	}

}
