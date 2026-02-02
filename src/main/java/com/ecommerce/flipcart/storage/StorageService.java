package com.ecommerce.flipcart.storage;

import org.springframework.core.io.Resource;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;


public interface StorageService {

	List<String> loadAll();

	String store(MultipartFile file) ;

	Resource load(String fileName);

	boolean delete(String fileName);

}