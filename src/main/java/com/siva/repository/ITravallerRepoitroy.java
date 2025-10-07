package com.siva.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import com.siva.entity.Travaller;

public interface ITravallerRepoitroy extends JpaRepository<Travaller, Integer> {
	
	
	/*@Query("SELECT DISTINCT t.tAdds FROM Travaller t")
	public List<String> findDistinctAddresses();
	*/
	@Query("SELECT t FROM Travaller t WHERE t.tName = :name AND t.tAdds = :address")
    List<Travaller> findByTNameAndTAdds(@Param("name") String name, @Param("address") String address);
	
	@Query(value = "SELECT * FROM Travaller FETCH FIRST :rows ROWS ONLY", nativeQuery = true)
    List<Travaller> fetchDynamicRows(@Param("rows") int rows);


}
