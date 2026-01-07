package com.jspider.hibernate_crud_operation.controller;

import com.jspider.hibernate_crud_operation.dao.ProductDao;

public class DeleteProductController {
	public static void main(String[] args) {
			
			boolean b=new ProductDao().deleteProductByIdDao(4567);
			
			String msg = b?"deleted":"id not found or check your code";
			
			System.out.println(msg);
		}

}
