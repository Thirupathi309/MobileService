package com.mobile.service;

import java.util.List;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.mobile.binding.FlipkartRequest;
import com.mobile.binding.FlipkartResponse;
import com.mobile.binding.MobileRequest;
import com.mobile.binding.MobileResponse;

public interface MobileService {
	
	public MobileResponse  saveDataInfo(MobileRequest request);
	
	public MobileResponse getId(Integer id);
	
	public MobileResponse  updededData(MobileRequest request,Integer id);
	
	public MobileResponse deleteIddata(Integer id);
	
	public List<MobileResponse> getAllData();
	
	public ResponseEntity<FlipkartResponse> saveData(FlipkartRequest request);
	
	public ResponseEntity<FlipkartResponse> getIdFlipkart(Integer id);
	
	public String  deleteData(Integer id);
	
	public ResponseEntity<FlipkartResponse>  updatedFlipkartData(FlipkartRequest request, Integer id);
	

	public ResponseEntity<List<FlipkartResponse>>  getAlldata();
	
	
	
	
	
	}


