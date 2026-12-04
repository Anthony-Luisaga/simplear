package com.tweebs.simplear.modules.weather;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.tweebs.simplear.modules.weather.dto.WeatherResponse;

import reactor.core.publisher.Mono;

@RestController
@RequestMapping("/weather")
public class WeatherController {

	private final WeatherService service;

	public WeatherController(WeatherService service) {
		this.service = service;
	}

	@GetMapping
	public Mono<WeatherResponse> getWeather(
		@RequestParam double latitude,
		@RequestParam double longitude) {

		return service.getWeather(latitude, longitude);
	}
}
