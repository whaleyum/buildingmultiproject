package com.gabriel.planms.entity;
import com.fasterxml.jackson.annotation.JsonFormat;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;
import javax.persistence.*;
import lombok.Data;
import java.util.Date;

@Data
@Entity
@Table(name = "planning_data")
public class PlanningData {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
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

	@UpdateTimestamp
	@Temporal(TemporalType.TIMESTAMP)
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+08:00")
	private Date lastUpdated;


	@CreationTimestamp
	@Temporal(TemporalType.TIMESTAMP)
	@JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+08:00")
	private Date created;

}
