package com.GST.Service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.GST.Dao.GSTDao;
import com.GST.Entity.GSTEntity;

@Service
public class GSTService {
	@Autowired
	GSTDao gc;
	
	public String gstpost(List<GSTEntity> a)
	{
		return gc.gstpost(a);
	}
	public Integer gsttax(Integer a)
	{
		return gc.gsttax(a);
	}

}
