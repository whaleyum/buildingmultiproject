package com.gabriel.planms;
import com.gabriel.planms.model.Planning;
import com.gabriel.planms.service.PlanningService;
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
import javafx.event.ActionEvent;
import javafx.fxml.Initializable;
import javafx.event.ActionEvent;
import javafx.scene.Node;
import javafx.stage.Window;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.image.ImageView;
import javafx.stage.Window;
import java.net.URL;
import java.util.ResourceBundle;
import lombok.Setter;

public class CreatePlanningController extends GenericPlanningController {
	public ImageView imgPlanning;
	@Override
	public void init() {
		clearFields("Edit");
		enableFields(true);
	}
	public void onSubmit(ActionEvent actionEvent) {
		try {
			Planning planning = toObject(false);
			Planning newPlanning = PlanningService.getService().create(planning);
			managePlanningController.refresh();
			Node node = ((Node) (actionEvent.getSource()));
			Window window = node.getScene().getWindow();
			window.hide();
			stage.setTitle("Manage Planning");
			stage.setScene(manageScene);
			stage.show();
		}
		catch (Exception e){
			showErrorDialog("Error encountered creating planning", e.getMessage());
		}
	}
	public void onClose(ActionEvent actionEvent) {
		super.onClose(actionEvent);
	}
}
