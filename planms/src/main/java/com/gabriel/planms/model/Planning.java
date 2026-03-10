package com.gabriel.planms.model;
import lombok.Data;
import java.util.Date;

@Data
public class Planning{
	private int id;
	private int projectId;
	private String projectName;
	private int projectManagerId;
	private String projectManagerName;
	private String description;
	private Date startDate;
	private Date endDate;
	private int statusId;
	private String statusName;
	private int issueId;
	private String issueName;
	private int issueStatusId;
	private String issueStatusName;
	private int budgetedTimeAmount;
	private int actualTimeAmount;
	private int resourceId;
	private String resourceName;
	private int resourceRoleId;
	private String resourceRoleName;
	private int resourceSkillId;
	private String resourceSkillName;
	private Date lastUpdated;
	private Date created;
	@Override
	public String toString(){
		return issueName;
	}
}
