package com.jsp.WeatherReportWebService.Repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.transaction.annotation.Transactional;

import com.jsp.WeatherReportWebService.Dto.Weather;

            // class name, datatype of primary key in database
public interface WeatherRepository extends JpaRepository<Weather, Integer>
{
		//it has inherited method  to perform CRUD operations
	
	@Query("select w from Weather w where w.city=?1")
	public List<Weather> findByCity(String city);
	
	@Query(value = "select * from Weather where date = ?1", nativeQuery = true)
	List<Weather> findByDate(String date);
	
	@Modifying
	@Transactional
	@Query("update Weather w set w.conditions=?1 where w.temperature=?2")
	public int updateByTemperature(String conditions , String temperature);

}
