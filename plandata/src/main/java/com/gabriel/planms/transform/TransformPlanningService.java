package com.gabriel.planms.transform;
import com.gabriel.planms.entity.PlanningData;
import com.gabriel.planms.model.Planning;
public interface TransformPlanningService {
	PlanningData transform(Planning planning);
	Planning transform(PlanningData planningData);
}
