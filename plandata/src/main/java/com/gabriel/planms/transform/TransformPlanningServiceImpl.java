package com.gabriel.planms.transform;
import com.gabriel.planms.entity.PlanningData;
import com.gabriel.planms.model.Planning;
import org.springframework.stereotype.Service;
@Service
public class TransformPlanningServiceImpl implements TransformPlanningService {
	@Override
	public PlanningData transform(Planning planning){
		PlanningData planningData = new PlanningData();
		planningData.setId(planning.getId());
		planningData.setProjectId(planning.getProjectId());
		planningData.setProjectName(planning.getProjectName());
		planningData.setProjectManagerId(planning.getProjectManagerId());
		planningData.setProjectManagerName(planning.getProjectManagerName());
		planningData.setDescription(planning.getDescription());
		planningData.setStartDate(planning.getStartDate());
		planningData.setEndDate(planning.getEndDate());
		planningData.setStatusId(planning.getStatusId());
		planningData.setStatusName(planning.getStatusName());
		planningData.setIssueId(planning.getIssueId());
		planningData.setIssueName(planning.getIssueName());
		planningData.setIssueStatusId(planning.getIssueStatusId());
		planningData.setIssueStatusName(planning.getIssueStatusName());
		planningData.setBudgetedTimeAmount(planning.getBudgetedTimeAmount());
		planningData.setActualTimeAmount(planning.getActualTimeAmount());
		planningData.setResourceId(planning.getResourceId());
		planningData.setResourceName(planning.getResourceName());
		planningData.setResourceRoleId(planning.getResourceRoleId());
		planningData.setResourceRoleName(planning.getResourceRoleName());
		planningData.setResourceSkillId(planning.getResourceSkillId());
		planningData.setResourceSkillName(planning.getResourceSkillName());
		return planningData;
	}
	@Override

	public Planning transform(PlanningData planningData){;
		Planning planning = new Planning();
		planning.setId(planningData.getId());
		planning.setProjectId(planningData.getProjectId());
		planning.setProjectName(planningData.getProjectName());
		planning.setProjectManagerId(planningData.getProjectManagerId());
		planning.setProjectManagerName(planningData.getProjectManagerName());
		planning.setDescription(planningData.getDescription());
		planning.setStartDate(planningData.getStartDate());
		planning.setEndDate(planningData.getEndDate());
		planning.setStatusId(planningData.getStatusId());
		planning.setStatusName(planningData.getStatusName());
		planning.setIssueId(planningData.getIssueId());
		planning.setIssueName(planningData.getIssueName());
		planning.setIssueStatusId(planningData.getIssueStatusId());
		planning.setIssueStatusName(planningData.getIssueStatusName());
		planning.setBudgetedTimeAmount(planningData.getBudgetedTimeAmount());
		planning.setActualTimeAmount(planningData.getActualTimeAmount());
		planning.setResourceId(planningData.getResourceId());
		planning.setResourceName(planningData.getResourceName());
		planning.setResourceRoleId(planningData.getResourceRoleId());
		planning.setResourceRoleName(planningData.getResourceRoleName());
		planning.setResourceSkillId(planningData.getResourceSkillId());
		planning.setResourceSkillName(planningData.getResourceSkillName());
		planning.setCreated(planningData.getCreated());
		planning.setLastUpdated(planningData.getLastUpdated());
		return planning;
	}
}
