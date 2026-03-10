package com.gabriel.planms.service;
import com.gabriel.planms.model.Planning;
public interface PlanningService {
	Planning[] getAll() throws Exception;
	Planning get(Integer id) throws Exception;
	Planning create(Planning planning) throws Exception;
	Planning update(Planning planning) throws Exception;
	void delete(Integer id) throws Exception;
}
