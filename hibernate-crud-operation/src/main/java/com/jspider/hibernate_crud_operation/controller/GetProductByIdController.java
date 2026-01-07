package com.jspider.hibernate_crud_operation.controller;

import com.jspider.hibernate_crud_operation.dao.ProductDao;
import com.jspider.hibernate_crud_operation.dto.Product;


public class GetProductByIdController {
	
	public static void main(String[] args) {
			
			Product product=new ProductDao().findProductByIdDao(4567);
			
			
			if(product!=null) {
				System.out.println(product);
			}else {
				System.out.println("given id not found");
			}
		}

}
