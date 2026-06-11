package com.reaplm.vendor_api.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.reaplm.vendor_api.model.Vendor;
import com.reaplm.vendor_api.service.VendorService;

@RestController
@RequestMapping("/api/vendors")
public class VendorController{
	
	private VendorService vendorService;
	
	public VendorController(VendorService vendorService) {
		this.vendorService = vendorService;
	}
	@GetMapping
	public ResponseEntity<?>getVendors(){
		
		List<Vendor> vendors = vendorService.getVendors(); 
        
        return ResponseEntity.ok(vendors);
		
	}
	@GetMapping(value="/health")
	public int health(){
		return 200;
	}
}
