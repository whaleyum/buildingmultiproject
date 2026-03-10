package com.gabriel.planms.service;
import com.gabriel.planms.model.Issue;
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
public class IssueService {
	Logger logger = LoggerFactory.getLogger(IssueService.class);
	@Value("${service.api.endpoint}")
	private String endpointUrl = "http://localhost:8080/api/issue";

	protected static IssueService service= null;
	public static IssueService getService(){
		if(service == null){
			service = new IssueService();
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

	public Issue get(Integer id) {
		String url = endpointUrl + "/" + Integer.toString(id);
		logger.info("get: "  + url);
		HttpHeaders headers = new HttpHeaders();
		HttpEntity request = new HttpEntity<>(null, headers);
		final ResponseEntity<Issue> response =
		getRestTemplate().exchange(url, HttpMethod.GET, request, Issue.class);
		return response.getBody();
	}

	public Issue[] getAll() {
		String url = endpointUrl;
		logger.info("getIssues: " + url);
		HttpHeaders headers = new HttpHeaders();
		HttpEntity request = new HttpEntity<>(null, headers);
		final ResponseEntity<Issue[]> response =
		getRestTemplate().exchange(url, HttpMethod.GET, request, Issue[].class);
		Issue[] issues = response.getBody();
		return issues;
	}

	public Issue create(Issue issue) {
		String url = endpointUrl;
		HttpHeaders headers = new HttpHeaders();
		HttpEntity<Issue> request = new HttpEntity<>(issue, headers);
		final ResponseEntity<Issue> response =
		getRestTemplate().exchange(url, HttpMethod.PUT, request, Issue.class);
		return response.getBody();
	}
	public Issue update(Issue issue) {
		logger.info("update: " + issue.toString());
		String url = endpointUrl;
		HttpHeaders headers = new HttpHeaders();
		HttpEntity<Issue> request = new HttpEntity<>(issue, headers);
		final ResponseEntity<Issue> response =
		getRestTemplate().exchange(url, HttpMethod.POST, request, Issue.class);
		return response.getBody();
	}

	public void delete(Integer id){
		logger.info("delete: " + Integer.toString(id));
		String url = endpointUrl + " / " + Integer.toString(id);
		HttpHeaders headers = new HttpHeaders();
		HttpEntity<Issue> request = new HttpEntity<>(null, headers);
		final ResponseEntity<Issue> response =
		getRestTemplate().exchange(url, HttpMethod.DELETE, request, Issue.class);
	}
}
