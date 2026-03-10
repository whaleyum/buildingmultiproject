package com.gabriel.planms.service;
import com.gabriel.planms.model.Project;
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
public class ProjectService {
	Logger logger = LoggerFactory.getLogger(ProjectService.class);
	@Value("${service.api.endpoint}")
	private String endpointUrl = "http://localhost:8080/api/project";

	protected static ProjectService service= null;
	public static ProjectService getService(){
		if(service == null){
			service = new ProjectService();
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

	public Project get(Integer id) {
		String url = endpointUrl + "/" + Integer.toString(id);
		logger.info("get: "  + url);
		HttpHeaders headers = new HttpHeaders();
		HttpEntity request = new HttpEntity<>(null, headers);
		final ResponseEntity<Project> response =
		getRestTemplate().exchange(url, HttpMethod.GET, request, Project.class);
		return response.getBody();
	}

	public Project[] getAll() {
		String url = endpointUrl;
		logger.info("getProjects: " + url);
		HttpHeaders headers = new HttpHeaders();
		HttpEntity request = new HttpEntity<>(null, headers);
		final ResponseEntity<Project[]> response =
		getRestTemplate().exchange(url, HttpMethod.GET, request, Project[].class);
		Project[] projects = response.getBody();
		return projects;
	}

	public Project create(Project project) {
		String url = endpointUrl;
		HttpHeaders headers = new HttpHeaders();
		HttpEntity<Project> request = new HttpEntity<>(project, headers);
		final ResponseEntity<Project> response =
		getRestTemplate().exchange(url, HttpMethod.PUT, request, Project.class);
		return response.getBody();
	}
	public Project update(Project project) {
		logger.info("update: " + project.toString());
		String url = endpointUrl;
		HttpHeaders headers = new HttpHeaders();
		HttpEntity<Project> request = new HttpEntity<>(project, headers);
		final ResponseEntity<Project> response =
		getRestTemplate().exchange(url, HttpMethod.POST, request, Project.class);
		return response.getBody();
	}

	public void delete(Integer id){
		logger.info("delete: " + Integer.toString(id));
		String url = endpointUrl + " / " + Integer.toString(id);
		HttpHeaders headers = new HttpHeaders();
		HttpEntity<Project> request = new HttpEntity<>(null, headers);
		final ResponseEntity<Project> response =
		getRestTemplate().exchange(url, HttpMethod.DELETE, request, Project.class);
	}
}
