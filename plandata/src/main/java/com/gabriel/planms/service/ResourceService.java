package com.gabriel.planms.service;
import com.gabriel.planms.model.Resource;
public interface ResourceService {
	Resource[] getAll() throws Exception;
	Resource get(Integer id) throws Exception;
	Resource create(Resource resource) throws Exception;
	Resource update(Resource resource) throws Exception;
	void delete(Integer id) throws Exception;
}
