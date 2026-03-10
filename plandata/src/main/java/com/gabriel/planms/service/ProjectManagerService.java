package com.gabriel.planms.service;
import com.gabriel.planms.model.ProjectManager;
public interface ProjectManagerService {
	ProjectManager[] getAll() throws Exception;
	ProjectManager get(Integer id) throws Exception;
	ProjectManager create(ProjectManager projectManager) throws Exception;
	ProjectManager update(ProjectManager projectManager) throws Exception;
	void delete(Integer id) throws Exception;
}
