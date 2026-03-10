package com.gabriel.planms.serviceimpl;
import com.gabriel.planms.entity.IssueData;
import com.gabriel.planms.model.Issue;
import com.gabriel.planms.repository.IssueDataRepository;
import com.gabriel.planms.service.IssueService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class IssueServiceImpl implements IssueService {
	Logger logger = LoggerFactory.getLogger(IssueServiceImpl.class);
	@Autowired
	IssueDataRepository issueDataRepository;
	@Autowired
	@Override
	public Issue[] getAll() {
		List<IssueData> issuesData = new ArrayList<>();
		List<Issue> issues = new ArrayList<>();
		issueDataRepository.findAll().forEach(issuesData::add);
		Iterator<IssueData> it = issuesData.iterator();
		while(it.hasNext()) {
			IssueData issueData = it.next();
			Issue issue = new Issue();
			issue.setId(issueData.getId());
			issue.setName(issueData.getName());
			issues.add(issue);
		}
		Issue[] array = new Issue[issues.size()];
		for  (int i=0; i<issues.size(); i++){
			array[i] = issues.get(i);
		}
		return array;
	}
	@Override
	public Issue create(Issue issue) {
		logger.info(" add:Input " + issue.toString());
		IssueData issueData = new IssueData();
		issueData.setName(issue.getName());
		issueData = issueDataRepository.save(issueData);
		logger.info(" add:Input " + issueData.toString());
			Issue newIssue = new Issue();
			newIssue.setId(issueData.getId());
			newIssue.setName(issueData.getName());
		return newIssue;
	}

	@Override
	public Issue update(Issue issue) {
		Issue updatedIssue = null;
		int id = issue.getId();
		Optional<IssueData> optional  = issueDataRepository.findById(issue.getId());
		if(optional.isPresent()){
			IssueData originalIssueData = new IssueData();
			originalIssueData.setId(issue.getId());
			originalIssueData.setName(issue.getName());
			originalIssueData.setCreated(optional.get().getCreated());
			IssueData issueData = issueDataRepository.save(originalIssueData);
			updatedIssue = new Issue();
			updatedIssue.setId(issueData.getId());
			updatedIssue.setName(issueData.getName());
			updatedIssue.setCreated(issueData.getCreated());
			updatedIssue.setLastUpdated(issueData.getLastUpdated());
		}
		else {
			logger.error("Issue record with id: " + Integer.toString(id) + " do not exist ");

		}
		return updatedIssue;
	}

	@Override
	public Issue get(Integer id) {
		logger.info(" Input id >> "+  Integer.toString(id) );
		Issue issue = null;
		Optional<IssueData> optional = issueDataRepository.findById(id);
		if(optional.isPresent()) {
			logger.info(" Is present >> ");
			issue = new Issue();
			issue.setId(optional.get().getId());
			issue.setName(optional.get().getName());
			issue.setCreated(optional.get().getCreated());
			issue.setLastUpdated(optional.get().getLastUpdated());
		}
		else {
			logger.info(" Failed >> unable to locate id: " +  Integer.toString(id)  );
		}
		return issue;
	}
	@Override
	public void delete(Integer id) {
		Issue issue = null;
		logger.info(" Input >> " +  Integer.toString(id));
		Optional<IssueData> optional = issueDataRepository.findById(id);
		if( optional.isPresent()) {
			IssueData issueDatum = optional.get();
			issueDataRepository.delete(optional.get());
			logger.info(" Successfully deleted Issue record with id: " + Integer.toString(id));
			issue = new Issue();
			issue.setId(optional.get().getId());
			issue.setName(optional.get().getName());
			issue.setCreated(optional.get().getCreated());
			issue.setLastUpdated(optional.get().getLastUpdated());
		}
		else {
			logger.error(" Unable to locate issue with id:" +  Integer.toString(id));
		}
	}
}
