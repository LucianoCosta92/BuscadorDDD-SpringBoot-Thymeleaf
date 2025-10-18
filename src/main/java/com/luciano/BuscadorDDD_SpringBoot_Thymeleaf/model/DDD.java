package com.luciano.BuscadorDDD_SpringBoot_Thymeleaf.model;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonProperty;

public class DDD {

	@JsonProperty("state")
	private String estado;

	@JsonProperty("cities")
	private List<String> cidades;

	public DDD() {
		super();
	}

	public DDD(String estado, List<String> cidades) {
		super();
		this.estado = estado;
		this.cidades = cidades;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public List<String> getCidades() {
		return cidades;
	}

	public void setCidades(List<String> cidades) {
		this.cidades = cidades;
	}

	@Override
	public String toString() {
		return "DDD [estado=" + estado + ", cidades=" + cidades + "]";
	}

}
