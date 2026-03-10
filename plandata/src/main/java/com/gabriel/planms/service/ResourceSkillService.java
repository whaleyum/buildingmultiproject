package com.gabriel.planms.service;
import com.gabriel.planms.model.ResourceSkill;
public interface ResourceSkillService {
	ResourceSkill[] getAll() throws Exception;
	ResourceSkill get(Integer id) throws Exception;
	ResourceSkill create(ResourceSkill resourceSkill) throws Exception;
	ResourceSkill update(ResourceSkill resourceSkill) throws Exception;
	void delete(Integer id) throws Exception;
}
