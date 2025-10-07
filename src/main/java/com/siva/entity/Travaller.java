package com.siva.entity;

import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.SequenceGenerator;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;

@AllArgsConstructor
@NoArgsConstructor
@Entity
@Table
@Data
public class Travaller {
	
	@SequenceGenerator(name = "gen1",sequenceName = "TravllerId",allocationSize = 1 ,initialValue = 4000)
	@GeneratedValue(generator = "gen1",strategy = GenerationType.SEQUENCE)
	@Id
	private Integer tid;
	@NonNull
	@Column(name="TravllerName", length=20)
	private String tName;
	
	@NonNull
	@Column(name="TravllerAddress", length=30)
	private String tAdds;
	
	@NonNull
	private Long tPhno;
	@Column( length=20)
	private String startLoc;
	
	@Column( length=20)
	private String endLoc;
	
	private LocalTime startTime;
	
	private LocalTime endTime;
	
	private LocalDate dob;
}
