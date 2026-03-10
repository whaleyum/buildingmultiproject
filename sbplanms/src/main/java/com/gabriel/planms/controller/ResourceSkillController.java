package com.gabriel.planms.controller;
import com.gabriel.planms.model.ResourceSkill;
import com.gabriel.planms.service.ResourceSkillService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
public class ResourceSkillController {
	Logger logger = LoggerFactory.getLogger( ResourceSkillController.class);
	@Autowired
	private ResourceSkillService resourceSkillService;
	@GetMapping("/api/resourceSkill")
	public ResponseEntity<?> listResourceSkill()
{
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			ResourceSkill[] resourceSkill = resourceSkillService.getAll();
			response =  ResponseEntity.ok().headers(headers).body(resourceSkill);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@PutMapping("api/resourceSkill")
	public ResponseEntity<?> add(@RequestBody ResourceSkill resourceSkill){
		logger.info("Input >> " + resourceSkill.toString() );
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			ResourceSkill newResourceSkill = resourceSkillService.create(resourceSkill);
			logger.info("created resourceSkill >> " + newResourceSkill.toString() );
			response = ResponseEntity.ok(newResourceSkill);
		}
		catch( Exception ex)
		{
			logger.error("Failed to retrieve resourceSkill with id : {}", ex.getMessage(), ex);
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@PostMapping("api/resourceSkill")
	public ResponseEntity<?> update(@RequestBody ResourceSkill resourceSkill){
		logger.info("Update Input >> resourceSkill.toString() ");
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			ResourceSkill newResourceSkill = resourceSkillService.update(resourceSkill);
			response = ResponseEntity.ok(resourceSkill);
		}
		catch( Exception ex)
		{
			logger.error("Failed to retrieve resourceSkill with id : {}", ex.getMessage(), ex);
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}

	@GetMapping("api/resourceSkill/{id}")
	public ResponseEntity<?> get(@PathVariable final Integer id){
		logger.info("Input resourceSkill id >> " + Integer.toString(id));
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			ResourceSkill resourceSkill = resourceSkillService.get(id);
			response = ResponseEntity.ok(resourceSkill);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@DeleteMapping("api/resourceSkill/{id}")
	public ResponseEntity<?> delete(@PathVariable final Integer id){
		logger.info("Input >> " + Integer.toString(id));
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			resourceSkillService.delete(id);
			response = ResponseEntity.ok(null);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
}
