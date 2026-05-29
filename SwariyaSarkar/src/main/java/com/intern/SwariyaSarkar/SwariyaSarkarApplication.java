package com.intern.SwariyaSarkar;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

import com.intern.SwariyaSarkar.Model.Product;
import com.intern.SwariyaSarkar.Repository.ProductRepo;

@SpringBootApplication
public class SwariyaSarkarApplication {

	public static void main(String[] args) {
		ApplicationContext context = SpringApplication.run(SwariyaSarkarApplication.class, args);
		Product p1 = context.getBean(Product.class) ;
		p1.setId(3);
		p1.setName("Apricots");
		p1.setPrice(150.0);
		ProductRepo repo = context.getBean(ProductRepo.class) ;
		repo.save(p1);

		System.out.println(repo.findAllProducts());
	}

}
