package com.gabriel.planms.serviceimpl;
import com.gabriel.planms.entity.PlanningData;
import com.gabriel.planms.model.Planning;
import com.gabriel.planms.repository.PlanningDataRepository;
import com.gabriel.planms.service.PlanningService;
import com.gabriel.planms.transform.TransformPlanningService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class PlanningServiceImpl implements PlanningService {
	Logger logger = LoggerFactory.getLogger(PlanningServiceImpl.class);
	@Autowired
	PlanningDataRepository planningDataRepository;
	@Autowired
	TransformPlanningService tansformPlanningService;
	@Override
	public Planning[] getAll() {
		List<PlanningData> planningsData = new ArrayList<>();
		List<Planning> plannings = new ArrayList<>();
		planningDataRepository.findAll().forEach(planningsData::add);
		Iterator<PlanningData> it = planningsData.iterator();
		while(it.hasNext()) {
			PlanningData planningData = it.next();
			Planning planning = tansformPlanningService.transform(planningData);
			plannings.add(planning);
		}
		Planning[] array = new Planning[plannings.size()];
		for  (int i=0; i<plannings.size(); i++){
			array[i] = plannings.get(i);
		}
		return array;
	}
	@Override
	public Planning create(Planning planning) {
		logger.info(" add:Input " + planning.toString());
		PlanningData planningData = tansformPlanningService.transform(planning);
		planningData = planningDataRepository.save(planningData);
		logger.info(" add:Input " + planningData.toString());
			Planning newPlanning = tansformPlanningService.transform(planningData);
		return newPlanning;
	}

	@Override
	public Planning update(Planning planning) {
		Planning updatedPlanning = null;
		int id = planning.getId();
		Optional<PlanningData> optional  = planningDataRepository.findById(planning.getId());
		if(optional.isPresent()){
			PlanningData originalPlanningData = tansformPlanningService.transform(planning);
			originalPlanningData.setCreated(optional.get().getCreated());
			PlanningData planningData = planningDataRepository.save(originalPlanningData);
			updatedPlanning = tansformPlanningService.transform(planningData);
		}
		else {
			logger.error("Planning record with id: " + Integer.toString(id) + " do not exist ");

		}
		return updatedPlanning;
	}

	@Override
	public Planning get(Integer id) {
		logger.info(" Input id >> "+  Integer.toString(id) );
		Planning planning = null;
		Optional<PlanningData> optional = planningDataRepository.findById(id);
		if(optional.isPresent()) {
			logger.info(" Is present >> ");
			planning = tansformPlanningService.transform(optional.get());
		}
		else {
			logger.info(" Failed >> unable to locate id: " +  Integer.toString(id)  );
		}
		return planning;
	}
	@Override
	public void delete(Integer id) {
		Planning planning = null;
		logger.info(" Input >> " +  Integer.toString(id));
		Optional<PlanningData> optional = planningDataRepository.findById(id);
		if( optional.isPresent()) {
			PlanningData planningDatum = optional.get();
			planningDataRepository.delete(optional.get());
			logger.info(" Successfully deleted Planning record with id: " + Integer.toString(id));
			planning = tansformPlanningService.transform(optional.get());
		}
		else {
			logger.error(" Unable to locate planning with id:" +  Integer.toString(id));
		}
	}
}
