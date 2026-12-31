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
	public MobileResponse save(MobileRequest request) {
		Mobile mobile = new Mobile();
		BeanUtils.copyProperties(request, mobile);
		
		Mobile save = mobileRepo.save(mobile);
		MobileResponse mobileResponse = new  MobileResponse();
		BeanUtils.copyProperties(save, mobileResponse);
		return mobileResponse;
	}

	@Override
	public MobileResponse getById(Integer id) {
		Optional<Mobile> byId = mobileRepo.findById(id);
		if(byId.isPresent()) {
			Mobile mobile = byId.get();
			
			MobileResponse mobileResponse = new  MobileResponse();
			BeanUtils.copyProperties(mobile, mobileResponse);
			return mobileResponse;
		}else {
			return null;
			
		}
	}

	@Override
	public MobileResponse updateById(MobileRequest request, Integer id) {
		
		Optional<Mobile> byId = mobileRepo.findById(id);
		if(byId.isPresent()) {
			Mobile mobile = byId.get();
			
			
			if(request.getBrandName()!=null && !(request.getBrandName().isBlank())) {
				mobile.setBrandName(request.getBrandName());
				
			}
			
			if(request.getBattry()!=null && !(request.getBattry().isEmpty())) {
				mobile.setBattry(request.getBattry());
			}
			
			if(request.getCamera()!=null && !(request.getCamera().isEmpty())) {
				mobile.setCamera(request.getCamera());
			}
			
			if(request.getMobileModel() !=null && !(request.getMobileModel().isEmpty())) {
				mobile.setMobileModel(request.getMobileModel());
			}
			
			if(request.getPrice()!=null) {
				mobile.setPrice(request.getPrice());
				
			}
			
			if(request.getMobileTyupe()!=null && !(request.getMobileTyupe().isEmpty())) {
				mobile.setMobileTyupe(request.getMobileTyupe());
			}
			
			if(request.getProcessor()!=null && !(request.getProcessor().isEmpty())) {
				mobile.setProcessor(request.getProcessor());
			}
			
			MobileResponse mobileResponse = new  MobileResponse();
			BeanUtils.copyProperties(mobile, mobileResponse);
			return mobileResponse;
		}else {
			return null;
			
		}
		
	
	}

	@Override
	public MobileResponse deleteById(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	@Override
	public List<MobileResponse> getAllData() {
		// TODO Auto-generated method stub
		return null;
	}
	
	
//	public ResponseEntity<FlipkartResponse> createFlipkart(FlipkartRequest request){
//		ResponseEntity<FlipkartResponse> saveData2 = feignClientImp.createFlipkart(request);
//		return saveData2;
//		
//	}
	
	public FlipkartResponse createFlipkart(FlipkartRequest request) {
		ResponseEntity<FlipkartResponse> flipkart = feignClientImp.createFlipkart(request);
		return flipkart.getBody();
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


