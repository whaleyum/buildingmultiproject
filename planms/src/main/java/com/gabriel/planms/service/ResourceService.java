package com.gabriel.planms.service;
import com.gabriel.planms.model.Resource;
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
public class ResourceService {
	Logger logger = LoggerFactory.getLogger(ResourceService.class);
	@Value("${service.api.endpoint}")
	private String endpointUrl = "http://localhost:8080/api/resource";

	protected static ResourceService service= null;
	public static ResourceService getService(){
		if(service == null){
			service = new ResourceService();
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

	public Resource get(Integer id) {
		String url = endpointUrl + "/" + Integer.toString(id);
		logger.info("get: "  + url);
		HttpHeaders headers = new HttpHeaders();
		HttpEntity request = new HttpEntity<>(null, headers);
		final ResponseEntity<Resource> response =
		getRestTemplate().exchange(url, HttpMethod.GET, request, Resource.class);
		return response.getBody();
	}

	public Resource[] getAll() {
		String url = endpointUrl;
		logger.info("getResources: " + url);
		HttpHeaders headers = new HttpHeaders();
		HttpEntity request = new HttpEntity<>(null, headers);
		final ResponseEntity<Resource[]> response =
		getRestTemplate().exchange(url, HttpMethod.GET, request, Resource[].class);
		Resource[] resources = response.getBody();
		return resources;
	}

	public Resource create(Resource resource) {
		String url = endpointUrl;
		HttpHeaders headers = new HttpHeaders();
		HttpEntity<Resource> request = new HttpEntity<>(resource, headers);
		final ResponseEntity<Resource> response =
		getRestTemplate().exchange(url, HttpMethod.PUT, request, Resource.class);
		return response.getBody();
	}
	public Resource update(Resource resource) {
		logger.info("update: " + resource.toString());
		String url = endpointUrl;
		HttpHeaders headers = new HttpHeaders();
		HttpEntity<Resource> request = new HttpEntity<>(resource, headers);
		final ResponseEntity<Resource> response =
		getRestTemplate().exchange(url, HttpMethod.POST, request, Resource.class);
		return response.getBody();
	}

	public void delete(Integer id){
		logger.info("delete: " + Integer.toString(id));
		String url = endpointUrl + " / " + Integer.toString(id);
		HttpHeaders headers = new HttpHeaders();
		HttpEntity<Resource> request = new HttpEntity<>(null, headers);
		final ResponseEntity<Resource> response =
		getRestTemplate().exchange(url, HttpMethod.DELETE, request, Resource.class);
	}
}
