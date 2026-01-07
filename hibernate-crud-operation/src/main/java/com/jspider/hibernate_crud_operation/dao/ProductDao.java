package com.jspider.hibernate_crud_operation.dao;

import java.util.List;

import com.jspider.hibernate_crud_operation.dto.Product;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jakarta.persistence.Persistence;
import jakarta.persistence.Query;

public class ProductDao {
	
	EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("jpa");

	EntityManager entityManager = entityManagerFactory.createEntityManager();

	EntityTransaction entityTransaction = entityManager.getTransaction();

	public Product saveProductDao(Product product) {

		try {
			if (!entityTransaction.isActive()) {
				entityTransaction.begin();
			}

			entityManager.persist(product);

			entityTransaction.commit();
			return product;
		} catch (Exception e) {
			e.printStackTrace();
			return null;
		}
	}

	public Product findProductByIdDao(int id) {

		Product product=entityManager.find(Product.class, id);
		
		return product!=null?product:null;
	}
	
	public boolean  deleteProductByIdDao(int id) {

		Product product=findProductByIdDao(id);
		
		if(product!=null) {
			entityTransaction.begin();
			
			entityManager.remove(product);
			
			entityTransaction.commit();
			
			return true;
		}
		
		return false;
	}
	
	public boolean  updateProductColorByIdDao(int id,String color) {

		Product product=findProductByIdDao(id);
		
		if(product!=null) {
			entityTransaction.begin();
			
			product.setColor(color);
			
			entityManager.merge(product);
			
			entityTransaction.commit();
			
			return true;
		}
		
		return false;
	}
	
	public List<Product> getAllProductData(){
		
		Query query=entityManager.createQuery("from Product");
		
		return query.getResultList();
		
	}

}
