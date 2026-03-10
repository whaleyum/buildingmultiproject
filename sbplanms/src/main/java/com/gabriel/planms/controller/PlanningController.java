package com.gabriel.planms.controller;
import com.gabriel.planms.model.Planning;
import com.gabriel.planms.service.PlanningService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
public class PlanningController {
	Logger logger = LoggerFactory.getLogger( PlanningController.class);
	@Autowired
	private PlanningService planningService;
	@GetMapping("/api/planning")
	public ResponseEntity<?> listPlanning()
{
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			Planning[] planning = planningService.getAll();
			response =  ResponseEntity.ok().headers(headers).body(planning);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@PutMapping("api/planning")
	public ResponseEntity<?> add(@RequestBody Planning planning){
		logger.info("Input >> " + planning.toString() );
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			Planning newPlanning = planningService.create(planning);
			logger.info("created planning >> " + newPlanning.toString() );
			response = ResponseEntity.ok(newPlanning);
		}
		catch( Exception ex)
		{
			logger.error("Failed to retrieve planning with id : {}", ex.getMessage(), ex);
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@PostMapping("api/planning")
	public ResponseEntity<?> update(@RequestBody Planning planning){
		logger.info("Update Input >> planning.toString() ");
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			Planning newPlanning = planningService.update(planning);
			response = ResponseEntity.ok(planning);
		}
		catch( Exception ex)
		{
			logger.error("Failed to retrieve planning with id : {}", ex.getMessage(), ex);
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}

	@GetMapping("api/planning/{id}")
	public ResponseEntity<?> get(@PathVariable final Integer id){
		logger.info("Input planning id >> " + Integer.toString(id));
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			Planning planning = planningService.get(id);
			response = ResponseEntity.ok(planning);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@DeleteMapping("api/planning/{id}")
	public ResponseEntity<?> delete(@PathVariable final Integer id){
		logger.info("Input >> " + Integer.toString(id));
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			planningService.delete(id);
			response = ResponseEntity.ok(null);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
}
