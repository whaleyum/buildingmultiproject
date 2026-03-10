package com.gabriel.planms.serviceimpl;
import com.gabriel.planms.entity.ProjectData;
import com.gabriel.planms.model.Project;
import com.gabriel.planms.repository.ProjectDataRepository;
import com.gabriel.planms.service.ProjectService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class ProjectServiceImpl implements ProjectService {
	Logger logger = LoggerFactory.getLogger(ProjectServiceImpl.class);
	@Autowired
	ProjectDataRepository projectDataRepository;
	@Autowired
	@Override
	public Project[] getAll() {
		List<ProjectData> projectsData = new ArrayList<>();
		List<Project> projects = new ArrayList<>();
		projectDataRepository.findAll().forEach(projectsData::add);
		Iterator<ProjectData> it = projectsData.iterator();
		while(it.hasNext()) {
			ProjectData projectData = it.next();
			Project project = new Project();
			project.setId(projectData.getId());
			project.setName(projectData.getName());
			projects.add(project);
		}
		Project[] array = new Project[projects.size()];
		for  (int i=0; i<projects.size(); i++){
			array[i] = projects.get(i);
		}
		return array;
	}
	@Override
	public Project create(Project project) {
		logger.info(" add:Input " + project.toString());
		ProjectData projectData = new ProjectData();
		projectData.setName(project.getName());
		projectData = projectDataRepository.save(projectData);
		logger.info(" add:Input " + projectData.toString());
			Project newProject = new Project();
			newProject.setId(projectData.getId());
			newProject.setName(projectData.getName());
		return newProject;
	}

	@Override
	public Project update(Project project) {
		Project updatedProject = null;
		int id = project.getId();
		Optional<ProjectData> optional  = projectDataRepository.findById(project.getId());
		if(optional.isPresent()){
			ProjectData originalProjectData = new ProjectData();
			originalProjectData.setId(project.getId());
			originalProjectData.setName(project.getName());
			originalProjectData.setCreated(optional.get().getCreated());
			ProjectData projectData = projectDataRepository.save(originalProjectData);
			updatedProject = new Project();
			updatedProject.setId(projectData.getId());
			updatedProject.setName(projectData.getName());
			updatedProject.setCreated(projectData.getCreated());
			updatedProject.setLastUpdated(projectData.getLastUpdated());
		}
		else {
			logger.error("Project record with id: " + Integer.toString(id) + " do not exist ");

		}
		return updatedProject;
	}

	@Override
	public Project get(Integer id) {
		logger.info(" Input id >> "+  Integer.toString(id) );
		Project project = null;
		Optional<ProjectData> optional = projectDataRepository.findById(id);
		if(optional.isPresent()) {
			logger.info(" Is present >> ");
			project = new Project();
			project.setId(optional.get().getId());
			project.setName(optional.get().getName());
			project.setCreated(optional.get().getCreated());
			project.setLastUpdated(optional.get().getLastUpdated());
		}
		else {
			logger.info(" Failed >> unable to locate id: " +  Integer.toString(id)  );
		}
		return project;
	}
	@Override
	public void delete(Integer id) {
		Project project = null;
		logger.info(" Input >> " +  Integer.toString(id));
		Optional<ProjectData> optional = projectDataRepository.findById(id);
		if( optional.isPresent()) {
			ProjectData projectDatum = optional.get();
			projectDataRepository.delete(optional.get());
			logger.info(" Successfully deleted Project record with id: " + Integer.toString(id));
			project = new Project();
			project.setId(optional.get().getId());
			project.setName(optional.get().getName());
			project.setCreated(optional.get().getCreated());
			project.setLastUpdated(optional.get().getLastUpdated());
		}
		else {
			logger.error(" Unable to locate project with id:" +  Integer.toString(id));
		}
	}
}
