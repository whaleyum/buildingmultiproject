package com.gabriel.planms.service;
import com.gabriel.planms.model.Planning;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.*;
import org.springframework.http.converter.HttpMessageConverter;
import org.springframework.http.converter.json.MappingJackson2HttpMessageConverter;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@Service
public class PlanningService {
	Logger logger = LoggerFactory.getLogger(PlanningService.class);
	@Value("${service.api.endpoint}")
	private String endpointUrl = "http://localhost:8080/api/planning";

	protected static PlanningService service= null;
	public static PlanningService getService(){
		if(service == null){
			service = new PlanningService();
		}
		return service;
	}

	RestTemplate restTemplate = null;
	public RestTemplate getRestTemplate() {
		if(restTemplate == null) {
		restTemplate = new RestTemplate();
			List<HttpMessageConverter<?>> messageConverters = new ArrayList<>();
			MappingJackson2HttpMessageConverter converter = new MappingJackson2HttpMessageConverter();
			converter.setSupportedMediaTypes(Collections.singletonList(MediaType.APPLICATION_JSON));
			messageConverters.add(converter);
			restTemplate.setMessageConverters(messageConverters);
		}
		return restTemplate;
	}

	public Planning get(Integer id) {
		String url = endpointUrl + "/" + Integer.toString(id);
		logger.info("get: "  + url);
		HttpHeaders headers = new HttpHeaders();
		HttpEntity request = new HttpEntity<>(null, headers);
		final ResponseEntity<Planning> response =
		getRestTemplate().exchange(url, HttpMethod.GET, request, Planning.class);
		return response.getBody();
	}

	public Planning[] getAll() {
		String url = endpointUrl;
		logger.info("getPlannings: " + url);
		HttpHeaders headers = new HttpHeaders();
		HttpEntity request = new HttpEntity<>(null, headers);
		final ResponseEntity<Planning[]> response =
		getRestTemplate().exchange(url, HttpMethod.GET, request, Planning[].class);
		Planning[] plannings = response.getBody();
		return plannings;
	}

	public Planning create(Planning planning) {
		String url = endpointUrl;
		HttpHeaders headers = new HttpHeaders();
		HttpEntity<Planning> request = new HttpEntity<>(planning, headers);
		final ResponseEntity<Planning> response =
		getRestTemplate().exchange(url, HttpMethod.PUT, request, Planning.class);
		return response.getBody();
	}
	public Planning update(Planning planning) {
		logger.info("update: " + planning.toString());
		String url = endpointUrl;
		HttpHeaders headers = new HttpHeaders();
		HttpEntity<Planning> request = new HttpEntity<>(planning, headers);
		final ResponseEntity<Planning> response =
		getRestTemplate().exchange(url, HttpMethod.POST, request, Planning.class);
		return response.getBody();
	}

	public void delete(Integer id){
		logger.info("delete: " + Integer.toString(id));
		String url = endpointUrl + " / " + Integer.toString(id);
		HttpHeaders headers = new HttpHeaders();
		HttpEntity<Planning> request = new HttpEntity<>(null, headers);
		final ResponseEntity<Planning> response =
		getRestTemplate().exchange(url, HttpMethod.DELETE, request, Planning.class);
	}
}
