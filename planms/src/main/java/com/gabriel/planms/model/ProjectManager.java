package com.gabriel.planms.model;
import lombok.Data;
import java.util.Date;

@Data
public class ProjectManager{
	private int id;
	private String name;
	private Date lastUpdated;
	private Date created;
	@Override
	public String toString(){
		return name;
	}
}
