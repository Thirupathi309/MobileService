package com.mobile.fiegn;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;

import com.mobile.binding.FlipkartRequest;
import com.mobile.binding.FlipkartResponse;


@FeignClient(name="Flipkart",url="http://localhost:7071/api/flipkart")
public interface FeignClientImp {
	
	@PostMapping("/createFlipkart")
	public ResponseEntity<FlipkartResponse> createFlipkart(@RequestBody FlipkartRequest request) ;
	
	@GetMapping("/getId/{id}")
	public ResponseEntity<FlipkartResponse> getIdFlipkart(@PathVariable Integer id);
	
	
	@DeleteMapping("/deleteData/{id}")
	public String  deleteData(@PathVariable Integer id);
	
	@PutMapping("/updatedData/{id}")
	public ResponseEntity<FlipkartResponse>  updatedFlipkartData(@RequestBody  FlipkartRequest request,@PathVariable Integer id);
	
	
	@GetMapping("/getAllDataFromFlipkart")
	public ResponseEntity<List<FlipkartResponse>>  getAlldata();

}
