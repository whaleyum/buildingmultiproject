package com.gabriel.planms.service;
import com.gabriel.planms.model.ResourceRole;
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
public class ResourceRoleService {
	Logger logger = LoggerFactory.getLogger(ResourceRoleService.class);
	@Value("${service.api.endpoint}")
	private String endpointUrl = "http://localhost:8080/api/resourceRole";

	protected static ResourceRoleService service= null;
	public static ResourceRoleService getService(){
		if(service == null){
			service = new ResourceRoleService();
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

	public ResourceRole get(Integer id) {
		String url = endpointUrl + "/" + Integer.toString(id);
		logger.info("get: "  + url);
		HttpHeaders headers = new HttpHeaders();
		HttpEntity request = new HttpEntity<>(null, headers);
		final ResponseEntity<ResourceRole> response =
		getRestTemplate().exchange(url, HttpMethod.GET, request, ResourceRole.class);
		return response.getBody();
	}

	public ResourceRole[] getAll() {
		String url = endpointUrl;
		logger.info("getResourceRoles: " + url);
		HttpHeaders headers = new HttpHeaders();
		HttpEntity request = new HttpEntity<>(null, headers);
		final ResponseEntity<ResourceRole[]> response =
		getRestTemplate().exchange(url, HttpMethod.GET, request, ResourceRole[].class);
		ResourceRole[] resourceRoles = response.getBody();
		return resourceRoles;
	}

	public ResourceRole create(ResourceRole resourceRole) {
		String url = endpointUrl;
		HttpHeaders headers = new HttpHeaders();
		HttpEntity<ResourceRole> request = new HttpEntity<>(resourceRole, headers);
		final ResponseEntity<ResourceRole> response =
		getRestTemplate().exchange(url, HttpMethod.PUT, request, ResourceRole.class);
		return response.getBody();
	}
	public ResourceRole update(ResourceRole resourceRole) {
		logger.info("update: " + resourceRole.toString());
		String url = endpointUrl;
		HttpHeaders headers = new HttpHeaders();
		HttpEntity<ResourceRole> request = new HttpEntity<>(resourceRole, headers);
		final ResponseEntity<ResourceRole> response =
		getRestTemplate().exchange(url, HttpMethod.POST, request, ResourceRole.class);
		return response.getBody();
	}

	public void delete(Integer id){
		logger.info("delete: " + Integer.toString(id));
		String url = endpointUrl + " / " + Integer.toString(id);
		HttpHeaders headers = new HttpHeaders();
		HttpEntity<ResourceRole> request = new HttpEntity<>(null, headers);
		final ResponseEntity<ResourceRole> response =
		getRestTemplate().exchange(url, HttpMethod.DELETE, request, ResourceRole.class);
	}
}
