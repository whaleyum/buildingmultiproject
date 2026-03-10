package com.gabriel.planms.service;
import com.gabriel.planms.model.IssueStatus;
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
public class IssueStatusService {
	Logger logger = LoggerFactory.getLogger(IssueStatusService.class);
	@Value("${service.api.endpoint}")
	private String endpointUrl = "http://localhost:8080/api/issueStatus";

	protected static IssueStatusService service= null;
	public static IssueStatusService getService(){
		if(service == null){
			service = new IssueStatusService();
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

	public IssueStatus get(Integer id) {
		String url = endpointUrl + "/" + Integer.toString(id);
		logger.info("get: "  + url);
		HttpHeaders headers = new HttpHeaders();
		HttpEntity request = new HttpEntity<>(null, headers);
		final ResponseEntity<IssueStatus> response =
		getRestTemplate().exchange(url, HttpMethod.GET, request, IssueStatus.class);
		return response.getBody();
	}

	public IssueStatus[] getAll() {
		String url = endpointUrl;
		logger.info("getIssueStatuss: " + url);
		HttpHeaders headers = new HttpHeaders();
		HttpEntity request = new HttpEntity<>(null, headers);
		final ResponseEntity<IssueStatus[]> response =
		getRestTemplate().exchange(url, HttpMethod.GET, request, IssueStatus[].class);
		IssueStatus[] issueStatuss = response.getBody();
		return issueStatuss;
	}

	public IssueStatus create(IssueStatus issueStatus) {
		String url = endpointUrl;
		HttpHeaders headers = new HttpHeaders();
		HttpEntity<IssueStatus> request = new HttpEntity<>(issueStatus, headers);
		final ResponseEntity<IssueStatus> response =
		getRestTemplate().exchange(url, HttpMethod.PUT, request, IssueStatus.class);
		return response.getBody();
	}
	public IssueStatus update(IssueStatus issueStatus) {
		logger.info("update: " + issueStatus.toString());
		String url = endpointUrl;
		HttpHeaders headers = new HttpHeaders();
		HttpEntity<IssueStatus> request = new HttpEntity<>(issueStatus, headers);
		final ResponseEntity<IssueStatus> response =
		getRestTemplate().exchange(url, HttpMethod.POST, request, IssueStatus.class);
		return response.getBody();
	}

	public void delete(Integer id){
		logger.info("delete: " + Integer.toString(id));
		String url = endpointUrl + " / " + Integer.toString(id);
		HttpHeaders headers = new HttpHeaders();
		HttpEntity<IssueStatus> request = new HttpEntity<>(null, headers);
		final ResponseEntity<IssueStatus> response =
		getRestTemplate().exchange(url, HttpMethod.DELETE, request, IssueStatus.class);
	}
}
