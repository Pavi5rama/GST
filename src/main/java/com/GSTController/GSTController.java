package com.GSTController;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.GSTEntity.GSTEntity;
import com.GSTService.GSTService;
@RestController
@RequestMapping(value="/gst/api")
public class GSTController {
	@Autowired
	GSTService es;
	@PostMapping(value="/Postvalue")
	public String postobj(@RequestBody List<GSTEntity> e)
	{
		return es.postobj(e);
	}
@GetMapping(value="/post/{d}")	
public Integer getVal(@PathVariable Integer d) {
	return es.getVal(d);
}
}