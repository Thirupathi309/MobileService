package com.mobile.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import com.mobile.binding.FlipkartRequest;
import com.mobile.binding.FlipkartResponse;
import com.mobile.binding.MobileRequest;
import com.mobile.binding.MobileResponse;
import com.mobile.service.MobileService;

@RestController
@RequestMapping("/api/mobile")
public class MobileController {
	private MobileService mobileService;

	public MobileController(MobileService mobileService) {
		this.mobileService = mobileService;
	}

	@PostMapping("/createMobile")
	public ResponseEntity<MobileResponse> save(@RequestBody MobileRequest request) {
		MobileResponse saveData = mobileService.save(request);
		return new ResponseEntity<MobileResponse>(saveData, HttpStatus.ACCEPTED);
	}

	@GetMapping("/{mobileId}")
	public ResponseEntity<MobileResponse> getById(Integer id) {
		MobileResponse byId = mobileService.getById(id);
		return new ResponseEntity<MobileResponse>(byId, HttpStatusCode.valueOf(200));
	}

	@PutMapping("/update{mobileId}")
	public ResponseEntity<MobileResponse> updateById(@RequestBody MobileRequest request, @PathVariable Integer id) {
		MobileResponse updateById = mobileService.updateById(request, id);
		return new ResponseEntity<MobileResponse>(updateById, HttpStatusCode.valueOf(201));
	}

//    @PostMapping("/path")
//    public ResponseEntity<FlipkartResponse> createFlipkart(@RequestBody FlipkartRequest request) {
//    	ResponseEntity<FlipkartResponse> saveData2 = mobileService.createFlipkart(request);
//		return saveData2;
//	}

	@PostMapping("/createFlipkart")
	public ResponseEntity<FlipkartResponse> createFlipkart(@RequestBody FlipkartRequest request) {
		FlipkartResponse flipkart = mobileService.createFlipkart(request);
		return ResponseEntity.status(HttpStatus.CREATED).body(flipkart);
	}

	@DeleteMapping("/deleteId/{id}")
	public String deleteData(@PathVariable Integer id) {
		String deleteData = mobileService.deleteData(id);
		return deleteData;
	}

	@PutMapping("/uptededtId/{id}")
	public ResponseEntity<FlipkartResponse> updatedFlipkartData(@RequestBody FlipkartRequest request,
			@PathVariable Integer id) {
		ResponseEntity<FlipkartResponse> updatedFlipkartData = mobileService.updatedFlipkartData(request, id);
		return updatedFlipkartData;
	}

	@GetMapping("/getAllDataFromFlipkart")
	public ResponseEntity<List<FlipkartResponse>> getAlldata() {
		ResponseEntity<List<FlipkartResponse>> alldata = mobileService.getAlldata();
		return alldata;
	}

}
