package com.mobile.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.mobile.binding.FlipkartRequest;
import com.mobile.binding.FlipkartResponse;
import com.mobile.binding.MobileRequest;
import com.mobile.binding.MobileResponse;
import com.mobile.service.MobileService;
@RestController

public class MobileController {
	private MobileService mobileService;
	
	
public MobileController(MobileService mobileService) {
		this.mobileService = mobileService;
	}

    @PostMapping("/saveData")
	public ResponseEntity<MobileResponse> saveData(@RequestBody  MobileRequest request) {
		MobileResponse saveData = mobileService.saveDataInfo(request);
		return new ResponseEntity<MobileResponse>(saveData,HttpStatus.ACCEPTED);

}
    @PostMapping("/path")
    public ResponseEntity<FlipkartResponse> saveData(@RequestBody FlipkartRequest request) {
    	ResponseEntity<FlipkartResponse> saveData2 = mobileService.saveData(request);
		return saveData2;
	}
    
    @DeleteMapping("/deleteId/{id}")
    public String  deleteData(@PathVariable Integer id) {
    	String deleteData = mobileService.deleteData(id);
    	return deleteData;	
    }
    @PutMapping("/uptededtId/{id}")
	public ResponseEntity<FlipkartResponse>  updatedFlipkartData(@RequestBody  FlipkartRequest request,@PathVariable Integer id) {
    	ResponseEntity<FlipkartResponse> updatedFlipkartData = mobileService.updatedFlipkartData(request, id);
		return updatedFlipkartData;
	}
    
    
    @GetMapping("/getAllDataFromFlipkart")
	public ResponseEntity<List<FlipkartResponse>>  getAlldata() {
    	ResponseEntity<List<FlipkartResponse>> alldata = mobileService.getAlldata();
		return alldata;
	}
	
}
