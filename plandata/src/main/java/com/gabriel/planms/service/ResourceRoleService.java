package com.gabriel.planms.service;
import com.gabriel.planms.model.ResourceRole;
public interface ResourceRoleService {
	ResourceRole[] getAll() throws Exception;
	ResourceRole get(Integer id) throws Exception;
	ResourceRole create(ResourceRole resourceRole) throws Exception;
	ResourceRole update(ResourceRole resourceRole) throws Exception;
	void delete(Integer id) throws Exception;
}
