package com.gabriel.planms.serviceimpl;
import com.gabriel.planms.entity.ProjectManagerData;
import com.gabriel.planms.model.ProjectManager;
import com.gabriel.planms.repository.ProjectManagerDataRepository;
import com.gabriel.planms.service.ProjectManagerService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class ProjectManagerServiceImpl implements ProjectManagerService {
	Logger logger = LoggerFactory.getLogger(ProjectManagerServiceImpl.class);
	@Autowired
	ProjectManagerDataRepository projectManagerDataRepository;
	@Autowired
	@Override
	public ProjectManager[] getAll() {
		List<ProjectManagerData> projectManagersData = new ArrayList<>();
		List<ProjectManager> projectManagers = new ArrayList<>();
		projectManagerDataRepository.findAll().forEach(projectManagersData::add);
		Iterator<ProjectManagerData> it = projectManagersData.iterator();
		while(it.hasNext()) {
			ProjectManagerData projectManagerData = it.next();
			ProjectManager projectManager = new ProjectManager();
			projectManager.setId(projectManagerData.getId());
			projectManager.setName(projectManagerData.getName());
			projectManagers.add(projectManager);
		}
		ProjectManager[] array = new ProjectManager[projectManagers.size()];
		for  (int i=0; i<projectManagers.size(); i++){
			array[i] = projectManagers.get(i);
		}
		return array;
	}
	@Override
	public ProjectManager create(ProjectManager projectManager) {
		logger.info(" add:Input " + projectManager.toString());
		ProjectManagerData projectManagerData = new ProjectManagerData();
		projectManagerData.setName(projectManager.getName());
		projectManagerData = projectManagerDataRepository.save(projectManagerData);
		logger.info(" add:Input " + projectManagerData.toString());
			ProjectManager newProjectManager = new ProjectManager();
			newProjectManager.setId(projectManagerData.getId());
			newProjectManager.setName(projectManagerData.getName());
		return newProjectManager;
	}

	@Override
	public ProjectManager update(ProjectManager projectManager) {
		ProjectManager updatedProjectManager = null;
		int id = projectManager.getId();
		Optional<ProjectManagerData> optional  = projectManagerDataRepository.findById(projectManager.getId());
		if(optional.isPresent()){
			ProjectManagerData originalProjectManagerData = new ProjectManagerData();
			originalProjectManagerData.setId(projectManager.getId());
			originalProjectManagerData.setName(projectManager.getName());
			originalProjectManagerData.setCreated(optional.get().getCreated());
			ProjectManagerData projectManagerData = projectManagerDataRepository.save(originalProjectManagerData);
			updatedProjectManager = new ProjectManager();
			updatedProjectManager.setId(projectManagerData.getId());
			updatedProjectManager.setName(projectManagerData.getName());
			updatedProjectManager.setCreated(projectManagerData.getCreated());
			updatedProjectManager.setLastUpdated(projectManagerData.getLastUpdated());
		}
		else {
			logger.error("ProjectManager record with id: " + Integer.toString(id) + " do not exist ");

		}
		return updatedProjectManager;
	}

	@Override
	public ProjectManager get(Integer id) {
		logger.info(" Input id >> "+  Integer.toString(id) );
		ProjectManager projectManager = null;
		Optional<ProjectManagerData> optional = projectManagerDataRepository.findById(id);
		if(optional.isPresent()) {
			logger.info(" Is present >> ");
			projectManager = new ProjectManager();
			projectManager.setId(optional.get().getId());
			projectManager.setName(optional.get().getName());
			projectManager.setCreated(optional.get().getCreated());
			projectManager.setLastUpdated(optional.get().getLastUpdated());
		}
		else {
			logger.info(" Failed >> unable to locate id: " +  Integer.toString(id)  );
		}
		return projectManager;
	}
	@Override
	public void delete(Integer id) {
		ProjectManager projectManager = null;
		logger.info(" Input >> " +  Integer.toString(id));
		Optional<ProjectManagerData> optional = projectManagerDataRepository.findById(id);
		if( optional.isPresent()) {
			ProjectManagerData projectManagerDatum = optional.get();
			projectManagerDataRepository.delete(optional.get());
			logger.info(" Successfully deleted ProjectManager record with id: " + Integer.toString(id));
			projectManager = new ProjectManager();
			projectManager.setId(optional.get().getId());
			projectManager.setName(optional.get().getName());
			projectManager.setCreated(optional.get().getCreated());
			projectManager.setLastUpdated(optional.get().getLastUpdated());
		}
		else {
			logger.error(" Unable to locate projectManager with id:" +  Integer.toString(id));
		}
	}
}
