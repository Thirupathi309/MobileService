package com.mobile.service;

import java.util.List;
import java.util.Optional;
import java.util.function.Function;

import org.springframework.beans.BeanUtils;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.repository.query.FluentQuery.FetchableFluentQuery;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.mobile.binding.FlipkartRequest;
import com.mobile.binding.FlipkartResponse;
import com.mobile.binding.MobileRequest;
import com.mobile.binding.MobileResponse;
import com.mobile.entity.Mobile;
import com.mobile.fiegn.FeignClientImp;
import com.mobile.repo.MobileRepo;

@Service

public class MobileServiceImp implements MobileService {
	private MobileRepo mobileRepo;
	private FeignClientImp feignClientImp;
	public MobileServiceImp(MobileRepo mobileRepo, FeignClientImp feignClientImp) {
		this.mobileRepo = mobileRepo;
		this.feignClientImp = feignClientImp;
	}

	@Override
	public MobileResponse saveDataInfo(MobileRequest request) {
		Mobile mobile = new Mobile();
		BeanUtils.copyProperties(request, mobile);
		
		Mobile save = mobileRepo.save(mobile);
		MobileResponse mobileResponse = new  MobileResponse();
		BeanUtils.copyProperties(save, mobileResponse);
		return mobileResponse;
	}

	@Override
	public MobileResponse getId(Integer id) {
	
		return null;
	}

	@Override
	public MobileResponse updededData(MobileRequest request, Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public MobileResponse deleteIddata(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<MobileResponse> getAllData() {
		// TODO Auto-generated method stub
		return null;
	}
	
	
	public ResponseEntity<FlipkartResponse> saveData(FlipkartRequest request){
		ResponseEntity<FlipkartResponse> saveData2 = feignClientImp.saveData(request);
		return saveData2;
		
	}
	
	public String  deleteData(Integer id) {
		String deleteData = feignClientImp.deleteData(id);
		return  deleteData;
		
	}
	
	public ResponseEntity<FlipkartResponse> getIdFlipkart(Integer id) {
		ResponseEntity<FlipkartResponse> idFlipkart = feignClientImp.getIdFlipkart(id);
		return idFlipkart;
	}
	public ResponseEntity<FlipkartResponse>  updatedFlipkartData(FlipkartRequest request, Integer id) {
		ResponseEntity<FlipkartResponse> updatedFlipkartData = feignClientImp.updatedFlipkartData(request, id);
		return updatedFlipkartData;
	}


	public ResponseEntity<List<FlipkartResponse>>  getAlldata() {
		ResponseEntity<List<FlipkartResponse>> alldata = feignClientImp.getAlldata();
		return alldata;
	}
	}


