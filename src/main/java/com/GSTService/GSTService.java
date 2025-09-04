package com.GSTService;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.GSTDao.GSTDao;
import com.GSTEntity.GSTEntity;
@Service

public class GSTService {
		@Autowired
		GSTDao ed;
		public String postobj(List<GSTEntity> e)
	{
		return ed.postobj(e);
	}
		public Integer getVal(Integer a) {
			
			return ed.getVal(a);
		}
}
