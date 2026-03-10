package com.gabriel.planms.serviceimpl;
import com.gabriel.planms.entity.ResourceSkillData;
import com.gabriel.planms.model.ResourceSkill;
import com.gabriel.planms.repository.ResourceSkillDataRepository;
import com.gabriel.planms.service.ResourceSkillService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class ResourceSkillServiceImpl implements ResourceSkillService {
	Logger logger = LoggerFactory.getLogger(ResourceSkillServiceImpl.class);
	@Autowired
	ResourceSkillDataRepository resourceSkillDataRepository;
	@Autowired
	@Override
	public ResourceSkill[] getAll() {
		List<ResourceSkillData> resourceSkillsData = new ArrayList<>();
		List<ResourceSkill> resourceSkills = new ArrayList<>();
		resourceSkillDataRepository.findAll().forEach(resourceSkillsData::add);
		Iterator<ResourceSkillData> it = resourceSkillsData.iterator();
		while(it.hasNext()) {
			ResourceSkillData resourceSkillData = it.next();
			ResourceSkill resourceSkill = new ResourceSkill();
			resourceSkill.setId(resourceSkillData.getId());
			resourceSkill.setName(resourceSkillData.getName());
			resourceSkills.add(resourceSkill);
		}
		ResourceSkill[] array = new ResourceSkill[resourceSkills.size()];
		for  (int i=0; i<resourceSkills.size(); i++){
			array[i] = resourceSkills.get(i);
		}
		return array;
	}
	@Override
	public ResourceSkill create(ResourceSkill resourceSkill) {
		logger.info(" add:Input " + resourceSkill.toString());
		ResourceSkillData resourceSkillData = new ResourceSkillData();
		resourceSkillData.setName(resourceSkill.getName());
		resourceSkillData = resourceSkillDataRepository.save(resourceSkillData);
		logger.info(" add:Input " + resourceSkillData.toString());
			ResourceSkill newResourceSkill = new ResourceSkill();
			newResourceSkill.setId(resourceSkillData.getId());
			newResourceSkill.setName(resourceSkillData.getName());
		return newResourceSkill;
	}

	@Override
	public ResourceSkill update(ResourceSkill resourceSkill) {
		ResourceSkill updatedResourceSkill = null;
		int id = resourceSkill.getId();
		Optional<ResourceSkillData> optional  = resourceSkillDataRepository.findById(resourceSkill.getId());
		if(optional.isPresent()){
			ResourceSkillData originalResourceSkillData = new ResourceSkillData();
			originalResourceSkillData.setId(resourceSkill.getId());
			originalResourceSkillData.setName(resourceSkill.getName());
			originalResourceSkillData.setCreated(optional.get().getCreated());
			ResourceSkillData resourceSkillData = resourceSkillDataRepository.save(originalResourceSkillData);
			updatedResourceSkill = new ResourceSkill();
			updatedResourceSkill.setId(resourceSkillData.getId());
			updatedResourceSkill.setName(resourceSkillData.getName());
			updatedResourceSkill.setCreated(resourceSkillData.getCreated());
			updatedResourceSkill.setLastUpdated(resourceSkillData.getLastUpdated());
		}
		else {
			logger.error("ResourceSkill record with id: " + Integer.toString(id) + " do not exist ");

		}
		return updatedResourceSkill;
	}

	@Override
	public ResourceSkill get(Integer id) {
		logger.info(" Input id >> "+  Integer.toString(id) );
		ResourceSkill resourceSkill = null;
		Optional<ResourceSkillData> optional = resourceSkillDataRepository.findById(id);
		if(optional.isPresent()) {
			logger.info(" Is present >> ");
			resourceSkill = new ResourceSkill();
			resourceSkill.setId(optional.get().getId());
			resourceSkill.setName(optional.get().getName());
			resourceSkill.setCreated(optional.get().getCreated());
			resourceSkill.setLastUpdated(optional.get().getLastUpdated());
		}
		else {
			logger.info(" Failed >> unable to locate id: " +  Integer.toString(id)  );
		}
		return resourceSkill;
	}
	@Override
	public void delete(Integer id) {
		ResourceSkill resourceSkill = null;
		logger.info(" Input >> " +  Integer.toString(id));
		Optional<ResourceSkillData> optional = resourceSkillDataRepository.findById(id);
		if( optional.isPresent()) {
			ResourceSkillData resourceSkillDatum = optional.get();
			resourceSkillDataRepository.delete(optional.get());
			logger.info(" Successfully deleted ResourceSkill record with id: " + Integer.toString(id));
			resourceSkill = new ResourceSkill();
			resourceSkill.setId(optional.get().getId());
			resourceSkill.setName(optional.get().getName());
			resourceSkill.setCreated(optional.get().getCreated());
			resourceSkill.setLastUpdated(optional.get().getLastUpdated());
		}
		else {
			logger.error(" Unable to locate resourceSkill with id:" +  Integer.toString(id));
		}
	}
}
