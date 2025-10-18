package com.luciano.BuscadorDDD_SpringBoot_Thymeleaf.controller;

import java.text.Collator;
import java.util.List;
import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.servlet.ModelAndView;

import com.luciano.BuscadorDDD_SpringBoot_Thymeleaf.model.DDD;
import com.luciano.BuscadorDDD_SpringBoot_Thymeleaf.service.BuscadorDDDService;

@Controller
@RequestMapping("/buscador")
public class BuscadorDDDController {

	@Autowired
	private BuscadorDDDService buscadorDDDService;

	@GetMapping
	public ModelAndView home() {
		ModelAndView mv = new ModelAndView("buscador");
		String titulo = "Buscador de DDD";
		String placeholder = "Digite o DDD";
		mv.addObject("titulo", titulo);
		mv.addObject("placeholder", placeholder);
		return mv;
	}

	@GetMapping(params = "ddd")
	public ModelAndView buscarDDD(@RequestParam("ddd") String ddd) {
		ModelAndView mv = new ModelAndView("buscador");
		mv.addObject("titulo", "Resultado da Busca");
		mv.addObject("placeholder", ddd);
		
		DDD dddInfo = this.buscadorDDDService.buscadorDDD(ddd);
		
		if (dddInfo == null) {
			mv.addObject("dddResultado", null);
			mv.addObject("erro", true);
			return mv;
		}
		
		List<String> cidades = dddInfo.getCidades();
		
		Locale ptBr = Locale.forLanguageTag("pt-BR");
		Collator collator = Collator.getInstance(ptBr);
		collator.setStrength(Collator.PRIMARY);
		cidades.sort(collator);
		
		mv.addObject("dddResultado", dddInfo);
		mv.addObject("cidades", cidades);
		
		/*if (dddInfo != null) {
			System.out.println("Resultado:\n");
			System.out.println("Estado: " + dddInfo.getEstado());
			System.out.println("Cidades: ");
			List<String> cidades = dddInfo.getCidades();
			
			Locale ptBr = Locale.forLanguageTag("pt-BR");
			Collator collator = Collator.getInstance(ptBr);
			collator.setStrength(Collator.PRIMARY);
			cidades.sort(collator);
			
			for (String c : cidades) {
				System.out.println(c);
			}
		}*/
		
		return mv;
	}

}
