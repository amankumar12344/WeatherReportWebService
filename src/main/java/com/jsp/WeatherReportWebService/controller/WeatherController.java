package com.jsp.WeatherReportWebService.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.jsp.WeatherReportWebService.Dto.Weather;
import com.jsp.WeatherReportWebService.Service.WeatherService;
@RestController
public class WeatherController {
	
	@Autowired
	WeatherService service;
	
	// REST API TO STORE WEATHER 
	@PostMapping("/weather")
	public String addinsertWeather(@RequestBody Weather weather)
	{
		return service.insertWeather(weather);
	}

	//REST API TO RETRIEVE ALL WEATHER OBJECTS FROM DB
	@GetMapping("/weather")
	public List<Weather> getAllWeatherReports()
	{
		return service.fetchAllWeatherReports();
	}
	
	//REST API TO RETRIEVE A SPECIFIC WEATHER OBJECT FROM DB
	@GetMapping("/byid")
	public Weather getWeatherReportById(@RequestParam int id)
	{
		return service.findWeatherById(id);
	}
	
	//REST API TO DELETE A WETHER OBJECT FROM DB
	@DeleteMapping("/weather")
	public String deleteWeatherReportById(@RequestParam int id)
	{
		return service.deleteWeatherById(id);
	}
	
	//REST API TO UPDATE WEATHER DETAILS
	@PutMapping("/weather")
	public Weather updateWeatherReport(@RequestParam int id ,
				@RequestParam String temp , @RequestParam String condt)
	{
		return service.updateWeather(id, temp, condt);
	}
	
	// REST API TO GET WEATHER REPORTS BASED ON CITY
	@GetMapping("/bycity")
	public List<Weather> getWeatherReportsByCity(@RequestParam String city)
	{
		return service.getWeatherByCity(city);
	}
	
	// REST API TO FETCH WEATHER REPORTS BASED ON DATE
	@GetMapping("date")
	public List<Weather> getWeatherReportsByDate(@RequestParam String date)
	{
		return service.getWeatherByDate(date);
	}
	
	// REST API TO UPDATE WEATHER CONDITIONS BASED ON TEMPERATURE
	@PutMapping("/update")
	public String updateWeatherCondition(@RequestParam String cond ,@RequestParam String temp)
	{
		return service.updateWeatherReports(cond, temp);
	}
}  
