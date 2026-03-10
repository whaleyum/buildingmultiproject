package com.gabriel.planms.serviceimpl;
import com.gabriel.planms.entity.IssueStatusData;
import com.gabriel.planms.model.IssueStatus;
import com.gabriel.planms.repository.IssueStatusDataRepository;
import com.gabriel.planms.service.IssueStatusService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
@Service
public class IssueStatusServiceImpl implements IssueStatusService {
	Logger logger = LoggerFactory.getLogger(IssueStatusServiceImpl.class);
	@Autowired
	IssueStatusDataRepository issueStatusDataRepository;
	@Autowired
	@Override
	public IssueStatus[] getAll() {
		List<IssueStatusData> issueStatussData = new ArrayList<>();
		List<IssueStatus> issueStatuss = new ArrayList<>();
		issueStatusDataRepository.findAll().forEach(issueStatussData::add);
		Iterator<IssueStatusData> it = issueStatussData.iterator();
		while(it.hasNext()) {
			IssueStatusData issueStatusData = it.next();
			IssueStatus issueStatus = new IssueStatus();
			issueStatus.setId(issueStatusData.getId());
			issueStatus.setName(issueStatusData.getName());
			issueStatuss.add(issueStatus);
		}
		IssueStatus[] array = new IssueStatus[issueStatuss.size()];
		for  (int i=0; i<issueStatuss.size(); i++){
			array[i] = issueStatuss.get(i);
		}
		return array;
	}
	@Override
	public IssueStatus create(IssueStatus issueStatus) {
		logger.info(" add:Input " + issueStatus.toString());
		IssueStatusData issueStatusData = new IssueStatusData();
		issueStatusData.setName(issueStatus.getName());
		issueStatusData = issueStatusDataRepository.save(issueStatusData);
		logger.info(" add:Input " + issueStatusData.toString());
			IssueStatus newIssueStatus = new IssueStatus();
			newIssueStatus.setId(issueStatusData.getId());
			newIssueStatus.setName(issueStatusData.getName());
		return newIssueStatus;
	}

	@Override
	public IssueStatus update(IssueStatus issueStatus) {
		IssueStatus updatedIssueStatus = null;
		int id = issueStatus.getId();
		Optional<IssueStatusData> optional  = issueStatusDataRepository.findById(issueStatus.getId());
		if(optional.isPresent()){
			IssueStatusData originalIssueStatusData = new IssueStatusData();
			originalIssueStatusData.setId(issueStatus.getId());
			originalIssueStatusData.setName(issueStatus.getName());
			originalIssueStatusData.setCreated(optional.get().getCreated());
			IssueStatusData issueStatusData = issueStatusDataRepository.save(originalIssueStatusData);
			updatedIssueStatus = new IssueStatus();
			updatedIssueStatus.setId(issueStatusData.getId());
			updatedIssueStatus.setName(issueStatusData.getName());
			updatedIssueStatus.setCreated(issueStatusData.getCreated());
			updatedIssueStatus.setLastUpdated(issueStatusData.getLastUpdated());
		}
		else {
			logger.error("IssueStatus record with id: " + Integer.toString(id) + " do not exist ");

		}
		return updatedIssueStatus;
	}

	@Override
	public IssueStatus get(Integer id) {
		logger.info(" Input id >> "+  Integer.toString(id) );
		IssueStatus issueStatus = null;
		Optional<IssueStatusData> optional = issueStatusDataRepository.findById(id);
		if(optional.isPresent()) {
			logger.info(" Is present >> ");
			issueStatus = new IssueStatus();
			issueStatus.setId(optional.get().getId());
			issueStatus.setName(optional.get().getName());
			issueStatus.setCreated(optional.get().getCreated());
			issueStatus.setLastUpdated(optional.get().getLastUpdated());
		}
		else {
			logger.info(" Failed >> unable to locate id: " +  Integer.toString(id)  );
		}
		return issueStatus;
	}
	@Override
	public void delete(Integer id) {
		IssueStatus issueStatus = null;
		logger.info(" Input >> " +  Integer.toString(id));
		Optional<IssueStatusData> optional = issueStatusDataRepository.findById(id);
		if( optional.isPresent()) {
			IssueStatusData issueStatusDatum = optional.get();
			issueStatusDataRepository.delete(optional.get());
			logger.info(" Successfully deleted IssueStatus record with id: " + Integer.toString(id));
			issueStatus = new IssueStatus();
			issueStatus.setId(optional.get().getId());
			issueStatus.setName(optional.get().getName());
			issueStatus.setCreated(optional.get().getCreated());
			issueStatus.setLastUpdated(optional.get().getLastUpdated());
		}
		else {
			logger.error(" Unable to locate issueStatus with id:" +  Integer.toString(id));
		}
	}
}
