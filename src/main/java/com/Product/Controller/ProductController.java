package com.Product.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.Product.Entity.ProductEntity;
import com.Product.Service.ProductService;

@RestController
@RequestMapping("/pro/api")
public class ProductController {
	@Autowired
	ProductService ps;
	
	@PostMapping("/getvalues")
	public String getPost(@RequestBody List<ProductEntity> a)
	{
		return ps.getPost(a);
	}
	@GetMapping("/getpostvalues")
	public List<ProductEntity> getAll()
	{
		return ps.getAll();
	}

}
