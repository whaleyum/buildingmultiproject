package com.gabriel.planms.service;
import com.gabriel.planms.model.ProjectManager;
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
public class ProjectManagerService {
	Logger logger = LoggerFactory.getLogger(ProjectManagerService.class);
	@Value("${service.api.endpoint}")
	private String endpointUrl = "http://localhost:8080/api/projectManager";

	protected static ProjectManagerService service= null;
	public static ProjectManagerService getService(){
		if(service == null){
			service = new ProjectManagerService();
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

	public ProjectManager get(Integer id) {
		String url = endpointUrl + "/" + Integer.toString(id);
		logger.info("get: "  + url);
		HttpHeaders headers = new HttpHeaders();
		HttpEntity request = new HttpEntity<>(null, headers);
		final ResponseEntity<ProjectManager> response =
		getRestTemplate().exchange(url, HttpMethod.GET, request, ProjectManager.class);
		return response.getBody();
	}

	public ProjectManager[] getAll() {
		String url = endpointUrl;
		logger.info("getProjectManagers: " + url);
		HttpHeaders headers = new HttpHeaders();
		HttpEntity request = new HttpEntity<>(null, headers);
		final ResponseEntity<ProjectManager[]> response =
		getRestTemplate().exchange(url, HttpMethod.GET, request, ProjectManager[].class);
		ProjectManager[] projectManagers = response.getBody();
		return projectManagers;
	}

	public ProjectManager create(ProjectManager projectManager) {
		String url = endpointUrl;
		HttpHeaders headers = new HttpHeaders();
		HttpEntity<ProjectManager> request = new HttpEntity<>(projectManager, headers);
		final ResponseEntity<ProjectManager> response =
		getRestTemplate().exchange(url, HttpMethod.PUT, request, ProjectManager.class);
		return response.getBody();
	}
	public ProjectManager update(ProjectManager projectManager) {
		logger.info("update: " + projectManager.toString());
		String url = endpointUrl;
		HttpHeaders headers = new HttpHeaders();
		HttpEntity<ProjectManager> request = new HttpEntity<>(projectManager, headers);
		final ResponseEntity<ProjectManager> response =
		getRestTemplate().exchange(url, HttpMethod.POST, request, ProjectManager.class);
		return response.getBody();
	}

	public void delete(Integer id){
		logger.info("delete: " + Integer.toString(id));
		String url = endpointUrl + " / " + Integer.toString(id);
		HttpHeaders headers = new HttpHeaders();
		HttpEntity<ProjectManager> request = new HttpEntity<>(null, headers);
		final ResponseEntity<ProjectManager> response =
		getRestTemplate().exchange(url, HttpMethod.DELETE, request, ProjectManager.class);
	}
}
