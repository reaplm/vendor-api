package com.reaplm.vendor_api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.reaplm.vendor_api.model.Vendor;
import com.reaplm.vendor_api.service.VendorService;

@RestController
public class VendorController{
	
	@Autowired
	private VendorService vendorService;
	
	public VendorController(VendorService vendorService) {
		this.vendorService = vendorService;
	}
	@GetMapping(value = "/")
	public List<Vendor> getVendors(){
		return vendorService.getVendors();
	}
	@GetMapping(value="/health")
	public int health(){
		return 200;
	}
}
