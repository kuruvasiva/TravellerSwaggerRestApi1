package com.siva.service;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.siva.entity.Travaller;
import com.siva.repository.ITravallerRepoitroy;

@Service
public class TrvallerServiceMnmgImpl implements ITravallerServiceMnmg {

	@Autowired
	private ITravallerRepoitroy travallerRepo;
	@Override
	public String registerTravaller(Travaller travller) {
		//use repository
		Integer idVal = travallerRepo.save(travller).getTid();
		
		return "Successfully registerd Travaller with Id Value"+idVal;
	}
	
	@Override
	public List<Travaller> getAllTravallers() {
		
		return travallerRepo.findAll().stream().sorted((t1,t2)->t1.getTid().compareTo(t2.getTid())).toList();
	}

	@Override
	public String updateOrRegisterTravaller(Travaller travaller) {
		
	 Optional<Travaller> tId = travallerRepo.findById(travaller.getTid());
	 
	 if(tId.isPresent()) {
	 
		 return "find and update Travaler With id :"+travallerRepo.save(travaller).getTid();
	 }
	 
	        return "Invalid id not in Database this id";
	}
	
	@Override
	public Travaller findByIdTavaller(Integer tId) {
		// TODO Auto-generated method stub
	   return travallerRepo.findById(tId).orElseThrow(()-> new IllegalArgumentException("Your enterd Id is Invalid"));
	}
	
	@Override
	public List<String> getAllAdressByTravallers() {
		
    //	return travallerRepo.findDistinctAddresses();
		return travallerRepo.findAll().stream().map(Travaller::getTAdds)
				.map(String::trim)
				//.map(String::toLowerCase)
				.distinct()
				.toList();
	}
	
	@Override
	public List<Travaller> fetchTNameAndTAddress(String name, String addrs) {
		
		return travallerRepo.findByTNameAndTAdds(name, addrs);
	}
	
	@Override
	public List<Travaller> fetchDynamicRows(int rows) {
		// TODO Auto-generated method stub
		return travallerRepo.fetchDynamicRows(rows);
	}
	
	@Override
	public String updateTravalerDOB(int tid, LocalDate dob) {
		Optional<Travaller> opt = travallerRepo.findById(tid);
		if(opt.isPresent())
		{
			Travaller travaller = opt.get();
			travaller.setDob(dob);
			
			return "Sucessfully update travaller DateOf Birth Id:"+travallerRepo.save(travaller).getTid();
		}else {
			return "Enter Valid Id......";
		}		
	}
	
	@Override
	public String deleteTravallerById(int id) {
		
		Optional<Travaller> opt = travallerRepo.findById(id);
		if(opt.isPresent()){
			travallerRepo.deleteById(opt.get().getTid());
			return "travaller found and Delete this Id:"+opt.get().getTid();
		}
		return "Travaller id is Not found...";
	}
	
	@Override
	public List<String> getAllTravalersNames() {
		
		List<String> tNames = travallerRepo.findAll().stream().distinct().map(Travaller::getTName).toList();
		
		return tNames;
	}
}
