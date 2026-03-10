package com.gabriel.planms.service;
import com.gabriel.planms.model.IssueStatus;
public interface IssueStatusService {
	IssueStatus[] getAll() throws Exception;
	IssueStatus get(Integer id) throws Exception;
	IssueStatus create(IssueStatus issueStatus) throws Exception;
	IssueStatus update(IssueStatus issueStatus) throws Exception;
	void delete(Integer id) throws Exception;
}
