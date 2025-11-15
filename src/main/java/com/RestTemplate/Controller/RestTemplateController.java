package com.RestTemplate.Controller;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.HttpMethod;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
public class RestTemplateController {
	@Autowired
	RestTemplate rt;
	@GetMapping("/getprodvalue")
	public List<PojoProduct> gettaxValue()
	{
		String url1="http://localhost:8085/pro/api/getpostvalues";
		String url2="http://localhost:8086/gst/api/gstget/";
		List<PojoProduct> x=rt.exchange(url1,HttpMethod.GET,null,new ParameterizedTypeReference<List<PojoProduct>>() {}).getBody();
		
		x.forEach(y->{
			int a=rt.exchange(url2+y.getHsnCode(),HttpMethod.GET,null,Integer.class).getBody();
			
			y.setPrice(y.getPrice()+y.getPrice()*a/100);
		});
		return x;
//		List<String> check=rt.exchange(url2, HttpMethod.GET,null,new ParameterizedTypeReference<List<String>>() {}).getBody();
//		
//		List<String> name=x.stream().filter(z->z.getName().equals(check)).map(y->y.getName().toUpperCase()).collect(Collectors.toList());
//		return name;
	}
}
