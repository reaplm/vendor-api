package com.reaplm.vendor_api.repository;


import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import com.reaplm.vendor_api.model.Vendor;

public interface VendorRepository extends JpaRepository<Vendor, Integer> {
	List<Vendor> findAllByCategory(String category);
}
