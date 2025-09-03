package com.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class controller {
	
	@GetMapping(value="/aws")
	public String getMet()
	{
		return "firstawsprgm";
	}
	@GetMapping(value="/aws1")
	public String getMeth()
	{
		return "firstawsprgmm";
	}
	@GetMapping(value="/aws2")
	public String getMetd()
	{
		return "firstawsprgmmm";
	}

}
