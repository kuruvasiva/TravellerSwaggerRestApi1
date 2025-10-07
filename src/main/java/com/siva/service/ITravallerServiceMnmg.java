package com.siva.service;

import java.time.LocalDate;
import java.util.List;

import com.siva.entity.Travaller;

public interface ITravallerServiceMnmg {

	public String registerTravaller(Travaller travller);
	
	public List<Travaller> getAllTravallers();
	
	public String updateOrRegisterTravaller(Travaller travaller);
	
	public Travaller findByIdTavaller(Integer tId);
	
	public List<String> getAllAdressByTravallers();
	
	public List<Travaller> fetchTNameAndTAddress(String name, String addrs);
	
	public List<Travaller> fetchDynamicRows(int rows);
	
	public String updateTravalerDOB(int tid, LocalDate dob);
	
	public String deleteTravallerById(int id);
	
	public List<String> getAllTravalersNames();
	
}
