package com.gabriel.planms.controller;
import com.gabriel.planms.model.Issue;
import com.gabriel.planms.service.IssueService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
@RestController
public class IssueController {
	Logger logger = LoggerFactory.getLogger( IssueController.class);
	@Autowired
	private IssueService issueService;
	@GetMapping("/api/issue")
	public ResponseEntity<?> listIssue()
{
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			Issue[] issue = issueService.getAll();
			response =  ResponseEntity.ok().headers(headers).body(issue);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@PutMapping("api/issue")
	public ResponseEntity<?> add(@RequestBody Issue issue){
		logger.info("Input >> " + issue.toString() );
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			Issue newIssue = issueService.create(issue);
			logger.info("created issue >> " + newIssue.toString() );
			response = ResponseEntity.ok(newIssue);
		}
		catch( Exception ex)
		{
			logger.error("Failed to retrieve issue with id : {}", ex.getMessage(), ex);
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@PostMapping("api/issue")
	public ResponseEntity<?> update(@RequestBody Issue issue){
		logger.info("Update Input >> issue.toString() ");
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			Issue newIssue = issueService.update(issue);
			response = ResponseEntity.ok(issue);
		}
		catch( Exception ex)
		{
			logger.error("Failed to retrieve issue with id : {}", ex.getMessage(), ex);
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}

	@GetMapping("api/issue/{id}")
	public ResponseEntity<?> get(@PathVariable final Integer id){
		logger.info("Input issue id >> " + Integer.toString(id));
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			Issue issue = issueService.get(id);
			response = ResponseEntity.ok(issue);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
	@DeleteMapping("api/issue/{id}")
	public ResponseEntity<?> delete(@PathVariable final Integer id){
		logger.info("Input >> " + Integer.toString(id));
		HttpHeaders headers = new HttpHeaders();
		ResponseEntity<?> response;
		try {
			issueService.delete(id);
			response = ResponseEntity.ok(null);
		}
		catch( Exception ex)
		{
			response = ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(ex.getMessage());
		}
		return response;
	}
}
