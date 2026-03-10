package com.gabriel.planms;
import com.gabriel.planms.model.Planning;
import com.gabriel.planms.model.Project;
import com.gabriel.planms.service.ProjectService;
import com.gabriel.planms.model.ProjectManager;
import com.gabriel.planms.service.ProjectManagerService;
import com.gabriel.planms.model.Status;
import com.gabriel.planms.service.StatusService;
import com.gabriel.planms.model.Issue;
import com.gabriel.planms.service.IssueService;
import com.gabriel.planms.model.IssueStatus;
import com.gabriel.planms.service.IssueStatusService;
import com.gabriel.planms.model.Resource;
import com.gabriel.planms.service.ResourceService;
import com.gabriel.planms.model.ResourceRole;
import com.gabriel.planms.service.ResourceRoleService;
import com.gabriel.planms.model.ResourceSkill;
import com.gabriel.planms.service.ResourceSkillService;
import java.time.Instant;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.Date;
import javafx.application.Platform;
import javafx.fxml.Initializable;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Stage;
import javafx.stage.Window;
import javafx.stage.Window;
import lombok.Setter;
import javafx.util.StringConverter;
import java.net.URL;
import javafx.scene.Node;
import javafx.event.ActionEvent;
import java.text.DateFormat;
import java.text.SimpleDateFormat;
import java.util.ResourceBundle;
import java.util.Locale;

public class GenericPlanningController implements Initializable{
	@Setter
	CreatePlanningController createPlanningController;

	@Setter
	DeletePlanningController deletePlanningController ;

	@Setter
	EditPlanningController editPlanningController;

	@Setter
	ManagePlanningController managePlanningController;

	@Setter
	Stage stage;

	@Setter
	Scene splashScene;

	@Setter
	Scene manageScene;

	@Setter
	public ListView<Planning> lvPlannings;

	@Setter
	public static Planning selectedItem;
	public TextField txtId;
	public ComboBox<Project> cmbProject;
	public TextField txtProjectName;
	public ComboBox<ProjectManager> cmbProjectManager;
	public TextField txtProjectManagerName;
	public TextField txtDescription;
	public DatePicker dtStartDate;
	public DatePicker dtEndDate;
	public ComboBox<Status> cmbStatus;
	public TextField txtStatusName;
	public ComboBox<Issue> cmbIssue;
	public TextField txtIssueName;
	public ComboBox<IssueStatus> cmbIssueStatus;
	public TextField txtIssueStatusName;
	public TextField txtBudgetedTimeAmount;
	public TextField txtActualTimeAmount;
	public ComboBox<Resource> cmbResource;
	public TextField txtResourceName;
	public ComboBox<ResourceRole> cmbResourceRole;
	public TextField txtResourceRoleName;
	public ComboBox<ResourceSkill> cmbResourceSkill;
	public TextField txtResourceSkillName;

	@Override
	public void initialize(URL url, ResourceBundle resourceBundle) {
		Project[] projects =  (Project[]) ProjectService.getService().getAll();
		cmbProject.getItems().addAll(projects);
		StringConverter<Project> projectConverter = new StringConverter<Project>() {
			@Override
			public String toString(Project project) {
			if(project==null)
				return "";
			else
				return project.toString();
			}
			@Override
			public Project fromString(String s) {
				if(!s.isEmpty()){
					for (Project project : projects) {
						if (s.equals(project.getName())){
							return project;
						}
					}
				}
				return null;
			}
		};
		cmbProject.setConverter(projectConverter);
		ProjectManager[] projectManagers =  (ProjectManager[]) ProjectManagerService.getService().getAll();
		cmbProjectManager.getItems().addAll(projectManagers);
		StringConverter<ProjectManager> projectManagerConverter = new StringConverter<ProjectManager>() {
			@Override
			public String toString(ProjectManager projectManager) {
			if(projectManager==null)
				return "";
			else
				return projectManager.toString();
			}
			@Override
			public ProjectManager fromString(String s) {
				if(!s.isEmpty()){
					for (ProjectManager projectManager : projectManagers) {
						if (s.equals(projectManager.getName())){
							return projectManager;
						}
					}
				}
				return null;
			}
		};
		cmbProjectManager.setConverter(projectManagerConverter);
		Status[] statuss =  (Status[]) StatusService.getService().getAll();
		cmbStatus.getItems().addAll(statuss);
		StringConverter<Status> statusConverter = new StringConverter<Status>() {
			@Override
			public String toString(Status status) {
			if(status==null)
				return "";
			else
				return status.toString();
			}
			@Override
			public Status fromString(String s) {
				if(!s.isEmpty()){
					for (Status status : statuss) {
						if (s.equals(status.getName())){
							return status;
						}
					}
				}
				return null;
			}
		};
		cmbStatus.setConverter(statusConverter);
		Issue[] issues =  (Issue[]) IssueService.getService().getAll();
		cmbIssue.getItems().addAll(issues);
		StringConverter<Issue> issueConverter = new StringConverter<Issue>() {
			@Override
			public String toString(Issue issue) {
			if(issue==null)
				return "";
			else
				return issue.toString();
			}
			@Override
			public Issue fromString(String s) {
				if(!s.isEmpty()){
					for (Issue issue : issues) {
						if (s.equals(issue.getName())){
							return issue;
						}
					}
				}
				return null;
			}
		};
		cmbIssue.setConverter(issueConverter);
		IssueStatus[] issueStatuss =  (IssueStatus[]) IssueStatusService.getService().getAll();
		cmbIssueStatus.getItems().addAll(issueStatuss);
		StringConverter<IssueStatus> issueStatusConverter = new StringConverter<IssueStatus>() {
			@Override
			public String toString(IssueStatus issueStatus) {
			if(issueStatus==null)
				return "";
			else
				return issueStatus.toString();
			}
			@Override
			public IssueStatus fromString(String s) {
				if(!s.isEmpty()){
					for (IssueStatus issueStatus : issueStatuss) {
						if (s.equals(issueStatus.getName())){
							return issueStatus;
						}
					}
				}
				return null;
			}
		};
		cmbIssueStatus.setConverter(issueStatusConverter);
		Resource[] resources =  (Resource[]) ResourceService.getService().getAll();
		cmbResource.getItems().addAll(resources);
		StringConverter<Resource> resourceConverter = new StringConverter<Resource>() {
			@Override
			public String toString(Resource resource) {
			if(resource==null)
				return "";
			else
				return resource.toString();
			}
			@Override
			public Resource fromString(String s) {
				if(!s.isEmpty()){
					for (Resource resource : resources) {
						if (s.equals(resource.getName())){
							return resource;
						}
					}
				}
				return null;
			}
		};
		cmbResource.setConverter(resourceConverter);
		ResourceRole[] resourceRoles =  (ResourceRole[]) ResourceRoleService.getService().getAll();
		cmbResourceRole.getItems().addAll(resourceRoles);
		StringConverter<ResourceRole> resourceRoleConverter = new StringConverter<ResourceRole>() {
			@Override
			public String toString(ResourceRole resourceRole) {
			if(resourceRole==null)
				return "";
			else
				return resourceRole.toString();
			}
			@Override
			public ResourceRole fromString(String s) {
				if(!s.isEmpty()){
					for (ResourceRole resourceRole : resourceRoles) {
						if (s.equals(resourceRole.getName())){
							return resourceRole;
						}
					}
				}
				return null;
			}
		};
		cmbResourceRole.setConverter(resourceRoleConverter);
		ResourceSkill[] resourceSkills =  (ResourceSkill[]) ResourceSkillService.getService().getAll();
		cmbResourceSkill.getItems().addAll(resourceSkills);
		StringConverter<ResourceSkill> resourceSkillConverter = new StringConverter<ResourceSkill>() {
			@Override
			public String toString(ResourceSkill resourceSkill) {
			if(resourceSkill==null)
				return "";
			else
				return resourceSkill.toString();
			}
			@Override
			public ResourceSkill fromString(String s) {
				if(!s.isEmpty()){
					for (ResourceSkill resourceSkill : resourceSkills) {
						if (s.equals(resourceSkill.getName())){
							return resourceSkill;
						}
					}
				}
				return null;
			}
		};
		cmbResourceSkill.setConverter(resourceSkillConverter);
		init();
	}
	protected void init(){
		System.out.println("Invoked from Generic Controller");
	}
	protected Planning toObject(boolean isEdit){
		Planning planning= new Planning();
		try {
			if(isEdit) {
				planning.setId(Integer.parseInt(txtId.getText()));
			}
			Project project = cmbProject.getSelectionModel().getSelectedItem();
			planning.setProjectId(project.getId());
			planning.setProjectName(project.getName());
			ProjectManager projectManager = cmbProjectManager.getSelectionModel().getSelectedItem();
			planning.setProjectManagerId(projectManager.getId());
			planning.setProjectManagerName(projectManager.getName());
			planning.setDescription(txtDescription.getText());
			planning.setStartDate(toDate(dtStartDate.getValue()));
			planning.setEndDate(toDate(dtEndDate.getValue()));
			Status status = cmbStatus.getSelectionModel().getSelectedItem();
			planning.setStatusId(status.getId());
			planning.setStatusName(status.getName());
			Issue issue = cmbIssue.getSelectionModel().getSelectedItem();
			planning.setIssueId(issue.getId());
			planning.setIssueName(issue.getName());
			IssueStatus issueStatus = cmbIssueStatus.getSelectionModel().getSelectedItem();
			planning.setIssueStatusId(issueStatus.getId());
			planning.setIssueStatusName(issueStatus.getName());
			planning.setBudgetedTimeAmount(Integer.parseInt(txtBudgetedTimeAmount.getText()));
			planning.setActualTimeAmount(Integer.parseInt(txtActualTimeAmount.getText()));
			Resource resource = cmbResource.getSelectionModel().getSelectedItem();
			planning.setResourceId(resource.getId());
			planning.setResourceName(resource.getName());
			ResourceRole resourceRole = cmbResourceRole.getSelectionModel().getSelectedItem();
			planning.setResourceRoleId(resourceRole.getId());
			planning.setResourceRoleName(resourceRole.getName());
			ResourceSkill resourceSkill = cmbResourceSkill.getSelectionModel().getSelectedItem();
			planning.setResourceSkillId(resourceSkill.getId());
			planning.setResourceSkillName(resourceSkill.getName());
		}catch (Exception e){
			showErrorDialog("Error" ,e.getMessage());
		}
		return planning;
	}
	protected void setFields(String action){
		String formattedDate;
		Planning planning = GenericPlanningController.selectedItem;
		SimpleDateFormat formatter = new SimpleDateFormat("mm/dd/yyyy", Locale.ENGLISH);
		txtId.setText(Integer.toString(planning.getId()));
		Project project = ProjectService.getService().get(planning.getProjectId());
		cmbProject.getSelectionModel().select(project);
		if(action.equals("Create") || action.equals("Edit")){
			cmbProject.setVisible(true);
			txtProjectName.setVisible(false);
			cmbProject.getSelectionModel().select(project);
		}
		else{
			cmbProject.setVisible(false);
			txtProjectName.setVisible(true);
			txtProjectName.setText(project.getName());
		}
		txtProjectName.setText(planning.getProjectName());
		ProjectManager projectManager = ProjectManagerService.getService().get(planning.getProjectManagerId());
		cmbProjectManager.getSelectionModel().select(projectManager);
		if(action.equals("Create") || action.equals("Edit")){
			cmbProjectManager.setVisible(true);
			txtProjectManagerName.setVisible(false);
			cmbProjectManager.getSelectionModel().select(projectManager);
		}
		else{
			cmbProjectManager.setVisible(false);
			txtProjectManagerName.setVisible(true);
			txtProjectManagerName.setText(projectManager.getName());
		}
		txtProjectManagerName.setText(planning.getProjectManagerName());
		txtDescription.setText(planning.getDescription());
		dtStartDate.setValue(toLocalDate(planning.getStartDate()));
		dtEndDate.setValue(toLocalDate(planning.getEndDate()));
		Status status = StatusService.getService().get(planning.getStatusId());
		cmbStatus.getSelectionModel().select(status);
		if(action.equals("Create") || action.equals("Edit")){
			cmbStatus.setVisible(true);
			txtStatusName.setVisible(false);
			cmbStatus.getSelectionModel().select(status);
		}
		else{
			cmbStatus.setVisible(false);
			txtStatusName.setVisible(true);
			txtStatusName.setText(status.getName());
		}
		txtStatusName.setText(planning.getStatusName());
		Issue issue = IssueService.getService().get(planning.getIssueId());
		cmbIssue.getSelectionModel().select(issue);
		if(action.equals("Create") || action.equals("Edit")){
			cmbIssue.setVisible(true);
			txtIssueName.setVisible(false);
			cmbIssue.getSelectionModel().select(issue);
		}
		else{
			cmbIssue.setVisible(false);
			txtIssueName.setVisible(true);
			txtIssueName.setText(issue.getName());
		}
		txtIssueName.setText(planning.getIssueName());
		IssueStatus issueStatus = IssueStatusService.getService().get(planning.getIssueStatusId());
		cmbIssueStatus.getSelectionModel().select(issueStatus);
		if(action.equals("Create") || action.equals("Edit")){
			cmbIssueStatus.setVisible(true);
			txtIssueStatusName.setVisible(false);
			cmbIssueStatus.getSelectionModel().select(issueStatus);
		}
		else{
			cmbIssueStatus.setVisible(false);
			txtIssueStatusName.setVisible(true);
			txtIssueStatusName.setText(issueStatus.getName());
		}
		txtIssueStatusName.setText(planning.getIssueStatusName());
		txtBudgetedTimeAmount.setText(Integer.toString(planning.getBudgetedTimeAmount()));
		txtActualTimeAmount.setText(Integer.toString(planning.getActualTimeAmount()));
		Resource resource = ResourceService.getService().get(planning.getResourceId());
		cmbResource.getSelectionModel().select(resource);
		if(action.equals("Create") || action.equals("Edit")){
			cmbResource.setVisible(true);
			txtResourceName.setVisible(false);
			cmbResource.getSelectionModel().select(resource);
		}
		else{
			cmbResource.setVisible(false);
			txtResourceName.setVisible(true);
			txtResourceName.setText(resource.getName());
		}
		txtResourceName.setText(planning.getResourceName());
		ResourceRole resourceRole = ResourceRoleService.getService().get(planning.getResourceRoleId());
		cmbResourceRole.getSelectionModel().select(resourceRole);
		if(action.equals("Create") || action.equals("Edit")){
			cmbResourceRole.setVisible(true);
			txtResourceRoleName.setVisible(false);
			cmbResourceRole.getSelectionModel().select(resourceRole);
		}
		else{
			cmbResourceRole.setVisible(false);
			txtResourceRoleName.setVisible(true);
			txtResourceRoleName.setText(resourceRole.getName());
		}
		txtResourceRoleName.setText(planning.getResourceRoleName());
		ResourceSkill resourceSkill = ResourceSkillService.getService().get(planning.getResourceSkillId());
		cmbResourceSkill.getSelectionModel().select(resourceSkill);
		if(action.equals("Create") || action.equals("Edit")){
			cmbResourceSkill.setVisible(true);
			txtResourceSkillName.setVisible(false);
			cmbResourceSkill.getSelectionModel().select(resourceSkill);
		}
		else{
			cmbResourceSkill.setVisible(false);
			txtResourceSkillName.setVisible(true);
			txtResourceSkillName.setText(resourceSkill.getName());
		}
		txtResourceSkillName.setText(planning.getResourceSkillName());
	}

	protected void clearFields(String action){
		txtId.setText("");
		cmbProject.getSelectionModel().clearSelection();
		txtProjectName.setText("");
		if(action.equals("Create") || action.equals("Edit")){
			cmbProject.setVisible(true);
			txtProjectName.setVisible(false);
		}
		else{
			cmbProject.setVisible(false);
			txtProjectName.setVisible(true);
		}
		//txtProjectName.setText("");
		cmbProjectManager.getSelectionModel().clearSelection();
		txtProjectManagerName.setText("");
		if(action.equals("Create") || action.equals("Edit")){
			cmbProjectManager.setVisible(true);
			txtProjectManagerName.setVisible(false);
		}
		else{
			cmbProjectManager.setVisible(false);
			txtProjectManagerName.setVisible(true);
		}
		//txtProjectManagerName.setText("");
		//txtDescription.setText("");
		//dtStartDate.setText("");
		//dtEndDate.setText("");
		cmbStatus.getSelectionModel().clearSelection();
		txtStatusName.setText("");
		if(action.equals("Create") || action.equals("Edit")){
			cmbStatus.setVisible(true);
			txtStatusName.setVisible(false);
		}
		else{
			cmbStatus.setVisible(false);
			txtStatusName.setVisible(true);
		}
		//txtStatusName.setText("");
		cmbIssue.getSelectionModel().clearSelection();
		txtIssueName.setText("");
		if(action.equals("Create") || action.equals("Edit")){
			cmbIssue.setVisible(true);
			txtIssueName.setVisible(false);
		}
		else{
			cmbIssue.setVisible(false);
			txtIssueName.setVisible(true);
		}
		//txtIssueName.setText("");
		cmbIssueStatus.getSelectionModel().clearSelection();
		txtIssueStatusName.setText("");
		if(action.equals("Create") || action.equals("Edit")){
			cmbIssueStatus.setVisible(true);
			txtIssueStatusName.setVisible(false);
		}
		else{
			cmbIssueStatus.setVisible(false);
			txtIssueStatusName.setVisible(true);
		}
		//txtIssueStatusName.setText("");
		//txtBudgetedTimeAmount.setText("");
		//txtActualTimeAmount.setText("");
		cmbResource.getSelectionModel().clearSelection();
		txtResourceName.setText("");
		if(action.equals("Create") || action.equals("Edit")){
			cmbResource.setVisible(true);
			txtResourceName.setVisible(false);
		}
		else{
			cmbResource.setVisible(false);
			txtResourceName.setVisible(true);
		}
		//txtResourceName.setText("");
		cmbResourceRole.getSelectionModel().clearSelection();
		txtResourceRoleName.setText("");
		if(action.equals("Create") || action.equals("Edit")){
			cmbResourceRole.setVisible(true);
			txtResourceRoleName.setVisible(false);
		}
		else{
			cmbResourceRole.setVisible(false);
			txtResourceRoleName.setVisible(true);
		}
		//txtResourceRoleName.setText("");
		cmbResourceSkill.getSelectionModel().clearSelection();
		txtResourceSkillName.setText("");
		if(action.equals("Create") || action.equals("Edit")){
			cmbResourceSkill.setVisible(true);
			txtResourceSkillName.setVisible(false);
		}
		else{
			cmbResourceSkill.setVisible(false);
			txtResourceSkillName.setVisible(true);
		}
		//txtResourceSkillName.setText("");
	}

	protected void enableFields(boolean enable){
		cmbProject.editableProperty().set(enable);
		txtProjectName.editableProperty().set(enable);
		txtProjectName.editableProperty().set(enable);
		cmbProjectManager.editableProperty().set(enable);
		txtProjectManagerName.editableProperty().set(enable);
		txtProjectManagerName.editableProperty().set(enable);
		txtDescription.editableProperty().set(enable);
		dtStartDate.editableProperty().set(enable);
		dtEndDate.editableProperty().set(enable);
		cmbStatus.editableProperty().set(enable);
		txtStatusName.editableProperty().set(enable);
		txtStatusName.editableProperty().set(enable);
		cmbIssue.editableProperty().set(enable);
		txtIssueName.editableProperty().set(enable);
		txtIssueName.editableProperty().set(enable);
		cmbIssueStatus.editableProperty().set(enable);
		txtIssueStatusName.editableProperty().set(enable);
		txtIssueStatusName.editableProperty().set(enable);
		txtBudgetedTimeAmount.editableProperty().set(enable);
		txtActualTimeAmount.editableProperty().set(enable);
		cmbResource.editableProperty().set(enable);
		txtResourceName.editableProperty().set(enable);
		txtResourceName.editableProperty().set(enable);
		cmbResourceRole.editableProperty().set(enable);
		txtResourceRoleName.editableProperty().set(enable);
		txtResourceRoleName.editableProperty().set(enable);
		cmbResourceSkill.editableProperty().set(enable);
		txtResourceSkillName.editableProperty().set(enable);
		txtResourceSkillName.editableProperty().set(enable);
	}

	public int getId(){
		return Integer.parseInt(txtId.getText());
	}

	protected void showErrorDialog(String message, String expandedMessage){
		Alert alert = new Alert(Alert.AlertType.ERROR);
		alert.setHeaderText(message);
		alert.getDialogPane().setExpandableContent(new ScrollPane(new TextArea(expandedMessage)));
		alert.showAndWait();
	}
	public void onBack(ActionEvent actionEvent) {
		Node node = ((Node) (actionEvent.getSource()));
		Window window = node.getScene().getWindow();
		window.hide();
		stage.setScene(manageScene);
		stage.show();
	}
	public void onClose(ActionEvent actionEvent) {
		Alert alert = new Alert(Alert.AlertType.CONFIRMATION, "Exit and loose changes? " , ButtonType.YES, ButtonType.NO, ButtonType.CANCEL);
		alert.showAndWait();
		if (alert.getResult() == ButtonType.YES) {
			Platform.exit();
		}
	}
	LocalDate toLocalDate(Date date){
		Instant instant = date.toInstant();
		ZoneId z = ZoneId.of("Singapore");
		ZonedDateTime zdt = instant.atZone( z );
		return zdt.toLocalDate();
	}
	protected Date toDate(LocalDate ld){
		ZoneId z = ZoneId.of("Singapore");
		ZonedDateTime zdt = ld.atStartOfDay(z);
		Instant instant  = zdt.toInstant();
		return Date.from(instant);
	}
}

