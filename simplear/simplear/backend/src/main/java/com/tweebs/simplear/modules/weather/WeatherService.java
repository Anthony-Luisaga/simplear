package com.tweebs.simplear.modules.weather;

import org.springframework.stereotype.Service;

import com.tweebs.simplear.modules.weather.dto.WeatherResponse;

import reactor.core.publisher.Mono;

@Service
public class WeatherService {

	private final WeatherClient client;

	public WeatherService(WeatherClient client) {
		this.client = client;
	}

	public Mono<WeatherResponse> getWeather(double latitude, double longitude) {
		return client.getWeather(latitude, longitude);
	}
}
