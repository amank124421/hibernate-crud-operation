package com.jspider.hibernate_crud_operation.controller;

import java.time.LocalDate;

import com.jspider.hibernate_crud_operation.dao.ProductDao;
import com.jspider.hibernate_crud_operation.dto.Product;


public class InsertProductController {
	
	public static void main(String[] args) {
	      
    	ProductDao dao=new ProductDao();
    	
    	Product product = new Product();
    	
    	product.setId(4567);
    	product.setName("marker");
    	product.setColor("blue");
    	product.setPrice(30);
    	product.setMfd(LocalDate.parse("2025-09-09"));
    	product.setExpd(LocalDate.parse("2025-12-12"));
    	
    	dao.saveProductDao(product);
    }

}
