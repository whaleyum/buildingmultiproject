package com.gabriel.planms.service;
import com.gabriel.planms.model.Project;
public interface ProjectService {
	Project[] getAll() throws Exception;
	Project get(Integer id) throws Exception;
	Project create(Project project) throws Exception;
	Project update(Project project) throws Exception;
	void delete(Integer id) throws Exception;
}
