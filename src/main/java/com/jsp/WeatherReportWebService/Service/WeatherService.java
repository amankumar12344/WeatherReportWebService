package com.jsp.WeatherReportWebService.Service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.jsp.WeatherReportWebService.Dto.Weather;
import com.jsp.WeatherReportWebService.Repository.WeatherRepository;
@Service
public class WeatherService 
{
	@Autowired
	WeatherRepository repository;
	
	// to insert weather object into DB
	public String insertWeather(Weather weather) 
	{
		repository.save(weather);
		return "Weather details are stored successfully...";
	}
	
	// to retrievel all weather object from DB
	public List<Weather> fetchAllWeatherReports()
	{
		return repository.findAll();
	}
	
	// to search and fetch an object based on ID(primary key)
	public Weather findWeatherById(int id)
	{
		Optional<Weather> opt = repository.findById(id);
		if(opt.isPresent())
		{
			return opt.get();
		}
		else
		{
			return null;
		}
	}
	
	// to delete a weather object from DB
	public String deleteWeatherById(int id) {
		
		Weather weather = findWeatherById(id);
		if(weather != null) {
			repository.delete(weather); // OR repository.deleteById(id)
			return "Weather report with ID : "+ id + " is deleted successfully.";
		}
		else {
			return "Weather report with id : "+id+" doesnt exist.";
		}
	}
	
	// to update Weather details (temperature and condition) in DB base in ID
	public Weather updateWeather(int id, String newTemperature, String newConditon) {
		
		Weather weather = findWeatherById(id);
		if (weather != null) {
			weather.setTemperature(newTemperature);
			weather.setConditions(newConditon);
			repository.save(weather);
			return weather;
		}
		else
			return null;
	}
	
	// to fetch weather reports based on city name
		public List<Weather> getWeatherByCity(String city)
		{
			return repository.findByCity(city);
		}
		
	// to fetch weather reports based on date
		public List<Weather> getWeatherByDate(String date)
		{
			return repository.findByDate(date);
		}
			//Update weather 
			public String updateWeatherReports(String conditions, String temperature)
			{
				int row = repository.updateByTemperature(conditions, temperature);
				if (row!=0)
				{
					return " Weather Details Updated Successfully...";
				}
				else
				{
					return "Weather Details Updation Faild....";
				}
			}
		}

