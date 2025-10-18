package com.luciano.BuscadorDDD_SpringBoot_Thymeleaf.service;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

import org.springframework.stereotype.Service;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.luciano.BuscadorDDD_SpringBoot_Thymeleaf.model.DDD;

@Service
public class BuscadorDDDService {

	private final HttpClient httpClient = HttpClient.newBuilder().version(HttpClient.Version.HTTP_2)
			.followRedirects(HttpClient.Redirect.NORMAL).connectTimeout(Duration.ofSeconds(10)).build();

	private final ObjectMapper mapper = new ObjectMapper();

	private static final String BRASIL_API_URL = "https://brasilapi.com.br/api/ddd/v1/";

	public DDD buscadorDDD(String ddd) {
		String url_string = BRASIL_API_URL + ddd;

		HttpRequest request = HttpRequest.newBuilder().timeout(Duration.ofSeconds(30)).uri(URI.create(url_string)).GET()
				.build();

		try {
			HttpResponse<String> response = httpClient.send(request, HttpResponse.BodyHandlers.ofString());

			int responseCode = response.statusCode();

			if (responseCode == 200) {
				System.out.println("DDD encontrado com sucesso. Código: " + responseCode);
				return mapper.readValue(response.body(), DDD.class);
			} else if (responseCode == 404) {
				System.err.println("DDD não encontrado. Código: " + responseCode);
				return null;
			} else {
				System.err.println("Erro desconhecido. Código: " + responseCode);
				return null;
			}

		} catch (Exception e) {
			System.out.println("Erro de comunicação: " + e.getMessage());
			e.printStackTrace();
			return null;
		}
	}

}
