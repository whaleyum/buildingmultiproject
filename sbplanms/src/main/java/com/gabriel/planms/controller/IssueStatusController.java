package com.gabriel.planms.controller;
import com.gabriel.planms.model.IssueStatus;
import com.gabriel.planms.service.IssueStatusService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
public class IssueStatusController {
	Logger logger = LoggerFactory.getLogger( IssueStatusController.class);
	@Autowired
	private IssueStatusService issueStatusService;
	@GetMapping("/api/issueStatus")
	public ResponseEntity<?> listIssueStatus()
{
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			IssueStatus[] issueStatus = issueStatusService.getAll();
			response =  ResponseEntity.ok().headers(headers).body(issueStatus);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@PutMapping("api/issueStatus")
	public ResponseEntity<?> add(@RequestBody IssueStatus issueStatus){
		logger.info("Input >> " + issueStatus.toString() );
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			IssueStatus newIssueStatus = issueStatusService.create(issueStatus);
			logger.info("created issueStatus >> " + newIssueStatus.toString() );
			response = ResponseEntity.ok(newIssueStatus);
		}
		catch( Exception ex)
		{
			logger.error("Failed to retrieve issueStatus with id : {}", ex.getMessage(), ex);
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@PostMapping("api/issueStatus")
	public ResponseEntity<?> update(@RequestBody IssueStatus issueStatus){
		logger.info("Update Input >> issueStatus.toString() ");
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			IssueStatus newIssueStatus = issueStatusService.update(issueStatus);
			response = ResponseEntity.ok(issueStatus);
		}
		catch( Exception ex)
		{
			logger.error("Failed to retrieve issueStatus with id : {}", ex.getMessage(), ex);
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}

	@GetMapping("api/issueStatus/{id}")
	public ResponseEntity<?> get(@PathVariable final Integer id){
		logger.info("Input issueStatus id >> " + Integer.toString(id));
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			IssueStatus issueStatus = issueStatusService.get(id);
			response = ResponseEntity.ok(issueStatus);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@DeleteMapping("api/issueStatus/{id}")
	public ResponseEntity<?> delete(@PathVariable final Integer id){
		logger.info("Input >> " + Integer.toString(id));
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			issueStatusService.delete(id);
			response = ResponseEntity.ok(null);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
}
