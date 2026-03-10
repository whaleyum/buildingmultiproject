package com.gabriel.planms.serviceimpl;
import com.gabriel.planms.entity.ResourceData;
import com.gabriel.planms.model.Resource;
import com.gabriel.planms.repository.ResourceDataRepository;
import com.gabriel.planms.service.ResourceService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class ResourceServiceImpl implements ResourceService {
	Logger logger = LoggerFactory.getLogger(ResourceServiceImpl.class);
	@Autowired
	ResourceDataRepository resourceDataRepository;
	@Autowired
	@Override
	public Resource[] getAll() {
		List<ResourceData> resourcesData = new ArrayList<>();
		List<Resource> resources = new ArrayList<>();
		resourceDataRepository.findAll().forEach(resourcesData::add);
		Iterator<ResourceData> it = resourcesData.iterator();
		while(it.hasNext()) {
			ResourceData resourceData = it.next();
			Resource resource = new Resource();
			resource.setId(resourceData.getId());
			resource.setName(resourceData.getName());
			resources.add(resource);
		}
		Resource[] array = new Resource[resources.size()];
		for  (int i=0; i<resources.size(); i++){
			array[i] = resources.get(i);
		}
		return array;
	}
	@Override
	public Resource create(Resource resource) {
		logger.info(" add:Input " + resource.toString());
		ResourceData resourceData = new ResourceData();
		resourceData.setName(resource.getName());
		resourceData = resourceDataRepository.save(resourceData);
		logger.info(" add:Input " + resourceData.toString());
			Resource newResource = new Resource();
			newResource.setId(resourceData.getId());
			newResource.setName(resourceData.getName());
		return newResource;
	}

	@Override
	public Resource update(Resource resource) {
		Resource updatedResource = null;
		int id = resource.getId();
		Optional<ResourceData> optional  = resourceDataRepository.findById(resource.getId());
		if(optional.isPresent()){
			ResourceData originalResourceData = new ResourceData();
			originalResourceData.setId(resource.getId());
			originalResourceData.setName(resource.getName());
			originalResourceData.setCreated(optional.get().getCreated());
			ResourceData resourceData = resourceDataRepository.save(originalResourceData);
			updatedResource = new Resource();
			updatedResource.setId(resourceData.getId());
			updatedResource.setName(resourceData.getName());
			updatedResource.setCreated(resourceData.getCreated());
			updatedResource.setLastUpdated(resourceData.getLastUpdated());
		}
		else {
			logger.error("Resource record with id: " + Integer.toString(id) + " do not exist ");

		}
		return updatedResource;
	}

	@Override
	public Resource get(Integer id) {
		logger.info(" Input id >> "+  Integer.toString(id) );
		Resource resource = null;
		Optional<ResourceData> optional = resourceDataRepository.findById(id);
		if(optional.isPresent()) {
			logger.info(" Is present >> ");
			resource = new Resource();
			resource.setId(optional.get().getId());
			resource.setName(optional.get().getName());
			resource.setCreated(optional.get().getCreated());
			resource.setLastUpdated(optional.get().getLastUpdated());
		}
		else {
			logger.info(" Failed >> unable to locate id: " +  Integer.toString(id)  );
		}
		return resource;
	}
	@Override
	public void delete(Integer id) {
		Resource resource = null;
		logger.info(" Input >> " +  Integer.toString(id));
		Optional<ResourceData> optional = resourceDataRepository.findById(id);
		if( optional.isPresent()) {
			ResourceData resourceDatum = optional.get();
			resourceDataRepository.delete(optional.get());
			logger.info(" Successfully deleted Resource record with id: " + Integer.toString(id));
			resource = new Resource();
			resource.setId(optional.get().getId());
			resource.setName(optional.get().getName());
			resource.setCreated(optional.get().getCreated());
			resource.setLastUpdated(optional.get().getLastUpdated());
		}
		else {
			logger.error(" Unable to locate resource with id:" +  Integer.toString(id));
		}
	}
}
