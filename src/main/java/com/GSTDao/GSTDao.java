package com.GSTDao;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Repository;

import com.GSTEntity.GSTEntity;
import com.GSTRespository.GSTRespository;

	@Repository
	public class GSTDao{
		@Autowired
		GSTRespository es;
		public String postobj(List<GSTEntity> e)
		{
			es.saveAll(e);
			return "Saved Sucessfully";
		}
		public Integer getVal(int a) {
			return es.getVal(a);
		}
	}
