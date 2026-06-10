package com.reaplm.vendor_api.service;


import java.util.List;

import org.springframework.stereotype.Service;

import com.reaplm.vendor_api.model.Vendor;
import com.reaplm.vendor_api.repository.VendorRepository;

@Service
public class VendorService {
	
	private VendorRepository vendorRepository;
	
	public VendorService(VendorRepository vendorRepository) {
		this.vendorRepository = vendorRepository;
	}
	
	public List<Vendor> getVendors(){
		 
		return vendorRepository.findAll();
	}

}

