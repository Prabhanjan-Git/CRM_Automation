package helper;

import model.Agent;
import pageObjects.AgentObject;

public class AgentHelper {

	
	public Agent getAgentFromUI(String agentName, String agentEmail, String agentCircle, String subGroup, String group, String role) {

		Agent agent = new Agent();

		// ✅ Build using your setter methods
		agent.setFirstName(agentName.split(" ")[0]);
		agent.setLastName(agentName.split(" ")[1]);

//		agent.setUsername(agentName);
		agent.setEmail(agentEmail);
		agent.setCircleId(agentCircle);
		agent.setPrimaryGroup(subGroup);
		agent.setPrimarySubGroup(group);
		agent.setUpdatedBy(role);

		// Convert if needed
		// agent.setLastLoginAt(parseTimestamp(agentPage.getLastLogin()));

		return agent;
	}
}
