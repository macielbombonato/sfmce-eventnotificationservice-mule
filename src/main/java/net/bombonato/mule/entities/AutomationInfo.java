package net.bombonato.mule.entities;


public class AutomationInfo {

	
    private Long automationInstanceEndTimeUTC;
    private String automationInstanceFileLocation;
    private String automationInstanceFilenameFromTrigger;
    private String automationInstanceRelativePath;
    private String automationInstanceScheduledTimeUTC;
    private Long automationInstanceStartTimeUTC;
    
    
	public String getAutomationInstanceFileLocation() {
		return automationInstanceFileLocation;
	}
	public void setAutomationInstanceFileLocation(String automationInstanceFileLocation) {
		this.automationInstanceFileLocation = automationInstanceFileLocation;
	}
	public String getAutomationInstanceFilenameFromTrigger() {
		return automationInstanceFilenameFromTrigger;
	}
	public void setAutomationInstanceFilenameFromTrigger(String automationInstanceFilenameFromTrigger) {
		this.automationInstanceFilenameFromTrigger = automationInstanceFilenameFromTrigger;
	}
	public String getAutomationInstanceRelativePath() {
		return automationInstanceRelativePath;
	}
	public void setAutomationInstanceRelativePath(String automationInstanceRelativePath) {
		this.automationInstanceRelativePath = automationInstanceRelativePath;
	}
	public String getAutomationInstanceScheduledTimeUTC() {
		return automationInstanceScheduledTimeUTC;
	}
	public void setAutomationInstanceScheduledTimeUTC(String automationInstanceScheduledTimeUTC) {
		this.automationInstanceScheduledTimeUTC = automationInstanceScheduledTimeUTC;
	}
	public Long getAutomationInstanceEndTimeUTC() {
		return automationInstanceEndTimeUTC;
	}
	public void setAutomationInstanceEndTimeUTC(Long automationInstanceEndTimeUTC) {
		this.automationInstanceEndTimeUTC = automationInstanceEndTimeUTC;
	}
	public Long getAutomationInstanceStartTimeUTC() {
		return automationInstanceStartTimeUTC;
	}
	public void setAutomationInstanceStartTimeUTC(Long automationInstanceStartTimeUTC) {
		this.automationInstanceStartTimeUTC = automationInstanceStartTimeUTC;
	}

	
}
