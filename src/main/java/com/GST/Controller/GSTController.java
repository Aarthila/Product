package com.GST.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.GST.Entity.GSTEntity;
import com.GST.Service.GSTService;

@RestController
@RequestMapping("/gst/api")
public class GSTController {
	@Autowired
	GSTService ge;

	@PostMapping("/gstvalue")
	public String gstpost(@RequestBody List<GSTEntity> a)
	{
		return ge.gstpost(a);
	}
	@GetMapping("/gstget/{a}")
	public Integer gsttax(@PathVariable Integer a)
	{
		return ge.gsttax(a);
		
	}

}
