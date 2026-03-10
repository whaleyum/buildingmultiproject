package com.gabriel.planms.service;
import com.gabriel.planms.model.ResourceSkill;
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
public class ResourceSkillService {
	Logger logger = LoggerFactory.getLogger(ResourceSkillService.class);
	@Value("${service.api.endpoint}")
	private String endpointUrl = "http://localhost:8080/api/resourceSkill";

	protected static ResourceSkillService service= null;
	public static ResourceSkillService getService(){
		if(service == null){
			service = new ResourceSkillService();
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

	public ResourceSkill get(Integer id) {
		String url = endpointUrl + "/" + Integer.toString(id);
		logger.info("get: "  + url);
		HttpHeaders headers = new HttpHeaders();
		HttpEntity request = new HttpEntity<>(null, headers);
		final ResponseEntity<ResourceSkill> response =
		getRestTemplate().exchange(url, HttpMethod.GET, request, ResourceSkill.class);
		return response.getBody();
	}

	public ResourceSkill[] getAll() {
		String url = endpointUrl;
		logger.info("getResourceSkills: " + url);
		HttpHeaders headers = new HttpHeaders();
		HttpEntity request = new HttpEntity<>(null, headers);
		final ResponseEntity<ResourceSkill[]> response =
		getRestTemplate().exchange(url, HttpMethod.GET, request, ResourceSkill[].class);
		ResourceSkill[] resourceSkills = response.getBody();
		return resourceSkills;
	}

	public ResourceSkill create(ResourceSkill resourceSkill) {
		String url = endpointUrl;
		HttpHeaders headers = new HttpHeaders();
		HttpEntity<ResourceSkill> request = new HttpEntity<>(resourceSkill, headers);
		final ResponseEntity<ResourceSkill> response =
		getRestTemplate().exchange(url, HttpMethod.PUT, request, ResourceSkill.class);
		return response.getBody();
	}
	public ResourceSkill update(ResourceSkill resourceSkill) {
		logger.info("update: " + resourceSkill.toString());
		String url = endpointUrl;
		HttpHeaders headers = new HttpHeaders();
		HttpEntity<ResourceSkill> request = new HttpEntity<>(resourceSkill, headers);
		final ResponseEntity<ResourceSkill> response =
		getRestTemplate().exchange(url, HttpMethod.POST, request, ResourceSkill.class);
		return response.getBody();
	}

	public void delete(Integer id){
		logger.info("delete: " + Integer.toString(id));
		String url = endpointUrl + " / " + Integer.toString(id);
		HttpHeaders headers = new HttpHeaders();
		HttpEntity<ResourceSkill> request = new HttpEntity<>(null, headers);
		final ResponseEntity<ResourceSkill> response =
		getRestTemplate().exchange(url, HttpMethod.DELETE, request, ResourceSkill.class);
	}
}
