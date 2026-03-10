package com.gabriel.planms.controller;
import com.gabriel.planms.model.ResourceRole;
import com.gabriel.planms.service.ResourceRoleService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
public class ResourceRoleController {
	Logger logger = LoggerFactory.getLogger( ResourceRoleController.class);
	@Autowired
	private ResourceRoleService resourceRoleService;
	@GetMapping("/api/resourceRole")
	public ResponseEntity<?> listResourceRole()
{
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			ResourceRole[] resourceRole = resourceRoleService.getAll();
			response =  ResponseEntity.ok().headers(headers).body(resourceRole);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@PutMapping("api/resourceRole")
	public ResponseEntity<?> add(@RequestBody ResourceRole resourceRole){
		logger.info("Input >> " + resourceRole.toString() );
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			ResourceRole newResourceRole = resourceRoleService.create(resourceRole);
			logger.info("created resourceRole >> " + newResourceRole.toString() );
			response = ResponseEntity.ok(newResourceRole);
		}
		catch( Exception ex)
		{
			logger.error("Failed to retrieve resourceRole with id : {}", ex.getMessage(), ex);
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@PostMapping("api/resourceRole")
	public ResponseEntity<?> update(@RequestBody ResourceRole resourceRole){
		logger.info("Update Input >> resourceRole.toString() ");
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			ResourceRole newResourceRole = resourceRoleService.update(resourceRole);
			response = ResponseEntity.ok(resourceRole);
		}
		catch( Exception ex)
		{
			logger.error("Failed to retrieve resourceRole with id : {}", ex.getMessage(), ex);
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}

	@GetMapping("api/resourceRole/{id}")
	public ResponseEntity<?> get(@PathVariable final Integer id){
		logger.info("Input resourceRole id >> " + Integer.toString(id));
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			ResourceRole resourceRole = resourceRoleService.get(id);
			response = ResponseEntity.ok(resourceRole);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@DeleteMapping("api/resourceRole/{id}")
	public ResponseEntity<?> delete(@PathVariable final Integer id){
		logger.info("Input >> " + Integer.toString(id));
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			resourceRoleService.delete(id);
			response = ResponseEntity.ok(null);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
}
