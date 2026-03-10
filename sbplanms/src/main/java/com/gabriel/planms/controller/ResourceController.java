package com.gabriel.planms.controller;
import com.gabriel.planms.model.Resource;
import com.gabriel.planms.service.ResourceService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
public class ResourceController {
	Logger logger = LoggerFactory.getLogger( ResourceController.class);
	@Autowired
	private ResourceService resourceService;
	@GetMapping("/api/resource")
	public ResponseEntity<?> listResource()
{
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			Resource[] resource = resourceService.getAll();
			response =  ResponseEntity.ok().headers(headers).body(resource);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@PutMapping("api/resource")
	public ResponseEntity<?> add(@RequestBody Resource resource){
		logger.info("Input >> " + resource.toString() );
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			Resource newResource = resourceService.create(resource);
			logger.info("created resource >> " + newResource.toString() );
			response = ResponseEntity.ok(newResource);
		}
		catch( Exception ex)
		{
			logger.error("Failed to retrieve resource with id : {}", ex.getMessage(), ex);
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@PostMapping("api/resource")
	public ResponseEntity<?> update(@RequestBody Resource resource){
		logger.info("Update Input >> resource.toString() ");
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			Resource newResource = resourceService.update(resource);
			response = ResponseEntity.ok(resource);
		}
		catch( Exception ex)
		{
			logger.error("Failed to retrieve resource with id : {}", ex.getMessage(), ex);
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}

	@GetMapping("api/resource/{id}")
	public ResponseEntity<?> get(@PathVariable final Integer id){
		logger.info("Input resource id >> " + Integer.toString(id));
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			Resource resource = resourceService.get(id);
			response = ResponseEntity.ok(resource);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@DeleteMapping("api/resource/{id}")
	public ResponseEntity<?> delete(@PathVariable final Integer id){
		logger.info("Input >> " + Integer.toString(id));
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			resourceService.delete(id);
			response = ResponseEntity.ok(null);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
}
