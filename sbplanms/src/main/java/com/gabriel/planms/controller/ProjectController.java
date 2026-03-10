package com.gabriel.planms.controller;
import com.gabriel.planms.model.Project;
import com.gabriel.planms.service.ProjectService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
public class ProjectController {
	Logger logger = LoggerFactory.getLogger( ProjectController.class);
	@Autowired
	private ProjectService projectService;
	@GetMapping("/api/project")
	public ResponseEntity<?> listProject()
{
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			Project[] project = projectService.getAll();
			response =  ResponseEntity.ok().headers(headers).body(project);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@PutMapping("api/project")
	public ResponseEntity<?> add(@RequestBody Project project){
		logger.info("Input >> " + project.toString() );
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			Project newProject = projectService.create(project);
			logger.info("created project >> " + newProject.toString() );
			response = ResponseEntity.ok(newProject);
		}
		catch( Exception ex)
		{
			logger.error("Failed to retrieve project with id : {}", ex.getMessage(), ex);
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@PostMapping("api/project")
	public ResponseEntity<?> update(@RequestBody Project project){
		logger.info("Update Input >> project.toString() ");
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			Project newProject = projectService.update(project);
			response = ResponseEntity.ok(project);
		}
		catch( Exception ex)
		{
			logger.error("Failed to retrieve project with id : {}", ex.getMessage(), ex);
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}

	@GetMapping("api/project/{id}")
	public ResponseEntity<?> get(@PathVariable final Integer id){
		logger.info("Input project id >> " + Integer.toString(id));
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			Project project = projectService.get(id);
			response = ResponseEntity.ok(project);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@DeleteMapping("api/project/{id}")
	public ResponseEntity<?> delete(@PathVariable final Integer id){
		logger.info("Input >> " + Integer.toString(id));
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			projectService.delete(id);
			response = ResponseEntity.ok(null);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
}
