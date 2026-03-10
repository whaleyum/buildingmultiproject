package com.gabriel.planms.serviceimpl;
import com.gabriel.planms.entity.ResourceRoleData;
import com.gabriel.planms.model.ResourceRole;
import com.gabriel.planms.repository.ResourceRoleDataRepository;
import com.gabriel.planms.service.ResourceRoleService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class ResourceRoleServiceImpl implements ResourceRoleService {
	Logger logger = LoggerFactory.getLogger(ResourceRoleServiceImpl.class);
	@Autowired
	ResourceRoleDataRepository resourceRoleDataRepository;
	@Autowired
	@Override
	public ResourceRole[] getAll() {
		List<ResourceRoleData> resourceRolesData = new ArrayList<>();
		List<ResourceRole> resourceRoles = new ArrayList<>();
		resourceRoleDataRepository.findAll().forEach(resourceRolesData::add);
		Iterator<ResourceRoleData> it = resourceRolesData.iterator();
		while(it.hasNext()) {
			ResourceRoleData resourceRoleData = it.next();
			ResourceRole resourceRole = new ResourceRole();
			resourceRole.setId(resourceRoleData.getId());
			resourceRole.setName(resourceRoleData.getName());
			resourceRoles.add(resourceRole);
		}
		ResourceRole[] array = new ResourceRole[resourceRoles.size()];
		for  (int i=0; i<resourceRoles.size(); i++){
			array[i] = resourceRoles.get(i);
		}
		return array;
	}
	@Override
	public ResourceRole create(ResourceRole resourceRole) {
		logger.info(" add:Input " + resourceRole.toString());
		ResourceRoleData resourceRoleData = new ResourceRoleData();
		resourceRoleData.setName(resourceRole.getName());
		resourceRoleData = resourceRoleDataRepository.save(resourceRoleData);
		logger.info(" add:Input " + resourceRoleData.toString());
			ResourceRole newResourceRole = new ResourceRole();
			newResourceRole.setId(resourceRoleData.getId());
			newResourceRole.setName(resourceRoleData.getName());
		return newResourceRole;
	}

	@Override
	public ResourceRole update(ResourceRole resourceRole) {
		ResourceRole updatedResourceRole = null;
		int id = resourceRole.getId();
		Optional<ResourceRoleData> optional  = resourceRoleDataRepository.findById(resourceRole.getId());
		if(optional.isPresent()){
			ResourceRoleData originalResourceRoleData = new ResourceRoleData();
			originalResourceRoleData.setId(resourceRole.getId());
			originalResourceRoleData.setName(resourceRole.getName());
			originalResourceRoleData.setCreated(optional.get().getCreated());
			ResourceRoleData resourceRoleData = resourceRoleDataRepository.save(originalResourceRoleData);
			updatedResourceRole = new ResourceRole();
			updatedResourceRole.setId(resourceRoleData.getId());
			updatedResourceRole.setName(resourceRoleData.getName());
			updatedResourceRole.setCreated(resourceRoleData.getCreated());
			updatedResourceRole.setLastUpdated(resourceRoleData.getLastUpdated());
		}
		else {
			logger.error("ResourceRole record with id: " + Integer.toString(id) + " do not exist ");

		}
		return updatedResourceRole;
	}

	@Override
	public ResourceRole get(Integer id) {
		logger.info(" Input id >> "+  Integer.toString(id) );
		ResourceRole resourceRole = null;
		Optional<ResourceRoleData> optional = resourceRoleDataRepository.findById(id);
		if(optional.isPresent()) {
			logger.info(" Is present >> ");
			resourceRole = new ResourceRole();
			resourceRole.setId(optional.get().getId());
			resourceRole.setName(optional.get().getName());
			resourceRole.setCreated(optional.get().getCreated());
			resourceRole.setLastUpdated(optional.get().getLastUpdated());
		}
		else {
			logger.info(" Failed >> unable to locate id: " +  Integer.toString(id)  );
		}
		return resourceRole;
	}
	@Override
	public void delete(Integer id) {
		ResourceRole resourceRole = null;
		logger.info(" Input >> " +  Integer.toString(id));
		Optional<ResourceRoleData> optional = resourceRoleDataRepository.findById(id);
		if( optional.isPresent()) {
			ResourceRoleData resourceRoleDatum = optional.get();
			resourceRoleDataRepository.delete(optional.get());
			logger.info(" Successfully deleted ResourceRole record with id: " + Integer.toString(id));
			resourceRole = new ResourceRole();
			resourceRole.setId(optional.get().getId());
			resourceRole.setName(optional.get().getName());
			resourceRole.setCreated(optional.get().getCreated());
			resourceRole.setLastUpdated(optional.get().getLastUpdated());
		}
		else {
			logger.error(" Unable to locate resourceRole with id:" +  Integer.toString(id));
		}
	}
}
