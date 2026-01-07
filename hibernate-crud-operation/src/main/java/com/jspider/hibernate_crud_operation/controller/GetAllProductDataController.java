package com.jspider.hibernate_crud_operation.controller;

import java.util.List;

import com.jspider.hibernate_crud_operation.dao.ProductDao;
import com.jspider.hibernate_crud_operation.dto.Product;
public class GetAllProductDataController {
	
	public static void main(String[] args) {
			
			List<Product> products=new ProductDao().getAllProductData();
			
			if(!products.isEmpty()) {
				
				for (Product product : products) {
					System.out.println(product);
				}
			}else {
				System.out.println("no data in your table");
			}
		}

}
