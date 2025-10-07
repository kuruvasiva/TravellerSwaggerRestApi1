package com.siva.rest;

import java.time.LocalDate;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.siva.entity.Travaller;
import com.siva.service.ITravallerServiceMnmg;

@RestController
@RequestMapping("/travaller-api")
public class TravalerRestApi {

	@Autowired
	private ITravallerServiceMnmg travallerService;
	
	@PostMapping("/save")
	public ResponseEntity<String> registerTravaller(@RequestBody Travaller travller)
	{
		try
		{
			//use service
			String msg = travallerService.registerTravaller(travller);
			return new ResponseEntity<String>(msg,HttpStatus.OK);
			
		}catch (Exception e) {
			
			 e.printStackTrace();
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@GetMapping("/travallers")
	public ResponseEntity<?> getAllTravallerDetails(){
	try
		{
			//use service
			List<Travaller> list = travallerService.getAllTravallers();
			return new ResponseEntity<List<Travaller>>(list,HttpStatus.OK);
			
		}catch (Exception e) {
			
			 e.printStackTrace();
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@PutMapping("/tupdate")
	public ResponseEntity<String> updateOrRegister(@RequestBody Travaller travaller) {
		
		try
		{
	     // use service
			String msg = travallerService.updateOrRegisterTravaller(travaller);
			return new ResponseEntity<String>(msg,HttpStatus.OK);
			
		}catch (Exception e) {
			
			 e.printStackTrace();
			return new ResponseEntity<String>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR);
		}	
	}
	
	@GetMapping("/travaller/{tid}")
	public ResponseEntity<Travaller> getfindById(@PathVariable Integer tid) {
		try {
			System.out.println("post man Id ::"+tid);
		Travaller travler = travallerService.findByIdTavaller(tid);
		System.out.println(travler);
		return new ResponseEntity<Travaller>(travler,HttpStatus.OK);
		}catch (Exception e) {
			
			 e.printStackTrace();
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}	
	}
	
	@GetMapping("/travallersAdress")
	public ResponseEntity<?>  getTravallerAllAddress(){
		try {
		// use service
			List<String> address = travallerService.getAllAdressByTravallers();
		return new ResponseEntity<List<String>>(address,HttpStatus.OK);
		}catch (Exception e) {
			
			 e.printStackTrace();
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@GetMapping("/allTravallersNames")
	public ResponseEntity<Object> getListOfTravallersNames() {
		try {
			//use service 
			List<String> listOfTNames = travallerService.getAllTravalersNames();
			return new ResponseEntity<>(listOfTNames,HttpStatus.OK);
			
		}catch (Exception e) {
			e.printStackTrace();
			return new ResponseEntity<>(e.getMessage(),HttpStatus.INTERNAL_SERVER_ERROR); 
		}
	}
	
	@GetMapping("/travallersAdress/{tname},{tadress}")
	public ResponseEntity<?>  getTravallerNameAndAddress(@PathVariable String tname,@PathVariable String tadress){
		try {
		// use service
			List<Travaller> travallers = travallerService.fetchTNameAndTAddress(tname, tadress);
		return new ResponseEntity<List<Travaller>>(travallers,HttpStatus.OK);
		}catch (Exception e) {
			
			 e.printStackTrace();
			return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}
	
	@GetMapping("/rows/{rows}")
	public ResponseEntity<?> getCountFirstRows(@PathVariable int rows){

		try {
			// use service
				List<Travaller> travallers = travallerService.fetchDynamicRows(rows);
			  return new ResponseEntity<List<Travaller>>(travallers,HttpStatus.OK);
			}catch (Exception e) {
				e.printStackTrace();
				return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
			}
	}
	@PatchMapping("/tdobUpdate/{tid}/{dob}")
	public String updateTrvallerDateOfBirth(@PathVariable int tid,@PathVariable LocalDate dob) {	
		try {
			// use service
			String msg = travallerService.updateTravalerDOB(tid, dob);
			return msg;
		}catch (Exception e) {
				e.printStackTrace();
				return "IntervalServerProblem";
			}	
	}
	
	@DeleteMapping("/dTravaler/{tid}")
	public ResponseEntity<String> deleteTRavalerById(@PathVariable int tid){
		
		try {
			// use service
			String msg = travallerService.deleteTravallerById(tid);
			return new ResponseEntity<>(msg,HttpStatus.OK);
			}catch (Exception e) {
				
				 e.printStackTrace();
				return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
			}	
	}
	
	@GetMapping("/ApplicationStop")
     public ResponseEntity<String> applicationStop(){
		
		try {
			// thread
			new Thread(()-> {
				
				try {
					Thread.sleep(5000);
					System.exit(0);
				} catch (InterruptedException e) {
					
					e.printStackTrace();
				}
			}).start();
			
			return new ResponseEntity<String>("Application is successfully stoped",HttpStatus.TEMPORARY_REDIRECT);
			}catch (Exception e) {
				
				 e.printStackTrace();
				return new ResponseEntity<>(HttpStatus.INTERNAL_SERVER_ERROR);
			}
			
	}
	
	
	
}
