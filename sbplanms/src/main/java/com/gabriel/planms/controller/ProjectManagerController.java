package com.gabriel.planms.controller;
import com.gabriel.planms.model.ProjectManager;
import com.gabriel.planms.service.ProjectManagerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
public class ProjectManagerController {
	Logger logger = LoggerFactory.getLogger( ProjectManagerController.class);
	@Autowired
	private ProjectManagerService projectManagerService;
	@GetMapping("/api/projectManager")
	public ResponseEntity<?> listProjectManager()
{
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			ProjectManager[] projectManager = projectManagerService.getAll();
			response =  ResponseEntity.ok().headers(headers).body(projectManager);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@PutMapping("api/projectManager")
	public ResponseEntity<?> add(@RequestBody ProjectManager projectManager){
		logger.info("Input >> " + projectManager.toString() );
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			ProjectManager newProjectManager = projectManagerService.create(projectManager);
			logger.info("created projectManager >> " + newProjectManager.toString() );
			response = ResponseEntity.ok(newProjectManager);
		}
		catch( Exception ex)
		{
			logger.error("Failed to retrieve projectManager with id : {}", ex.getMessage(), ex);
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@PostMapping("api/projectManager")
	public ResponseEntity<?> update(@RequestBody ProjectManager projectManager){
		logger.info("Update Input >> projectManager.toString() ");
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			ProjectManager newProjectManager = projectManagerService.update(projectManager);
			response = ResponseEntity.ok(projectManager);
		}
		catch( Exception ex)
		{
			logger.error("Failed to retrieve projectManager with id : {}", ex.getMessage(), ex);
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}

	@GetMapping("api/projectManager/{id}")
	public ResponseEntity<?> get(@PathVariable final Integer id){
		logger.info("Input projectManager id >> " + Integer.toString(id));
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			ProjectManager projectManager = projectManagerService.get(id);
			response = ResponseEntity.ok(projectManager);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@DeleteMapping("api/projectManager/{id}")
	public ResponseEntity<?> delete(@PathVariable final Integer id){
		logger.info("Input >> " + Integer.toString(id));
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			projectManagerService.delete(id);
			response = ResponseEntity.ok(null);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
}
