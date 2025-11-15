package com.Product.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.Product.Dao.ProductDao;
import com.Product.Entity.ProductEntity;

@Service
public class ProductService {
	@Autowired
	ProductDao pd;
	
	public String getPost(List<ProductEntity> a)
	{
		return pd.getPost(a);
	}
	public List<ProductEntity> getAll()
	{
		return pd.getAll();
	}
	

}
