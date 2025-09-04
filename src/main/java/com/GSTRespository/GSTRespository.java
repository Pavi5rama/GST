package com.GSTRespository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import com.GSTEntity.GSTEntity;

	public interface GSTRespository extends JpaRepository<GSTEntity,Integer>{
   @Query(value="Select percentage From gsttable Where hsncode=?",nativeQuery=true)
   		Integer getVal(Integer b);
	}