package com.gabriel.planms.service;
import com.gabriel.planms.model.Issue;
public interface IssueService {
	Issue[] getAll() throws Exception;
	Issue get(Integer id) throws Exception;
	Issue create(Issue issue) throws Exception;
	Issue update(Issue issue) throws Exception;
	void delete(Integer id) throws Exception;
}
