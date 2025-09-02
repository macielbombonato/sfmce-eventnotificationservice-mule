package net.bombonato.mule.entities;

public class Automation {
	
	private AutomationInfo info;

    private String automationCustomerKey;
    private String automationInstanceId;
    private String automationInstanceStatus;
    private String automationName;
    private String automationType;
    private String eventCategoryType;
    private Long timestampUTC;
    private String eid;
    private String mid;
    
    
	public AutomationInfo getInfo() {
		return info;
	}
	public void setInfo(AutomationInfo info) {
		this.info = info;
	}
	public String getAutomationCustomerKey() {
		return automationCustomerKey;
	}
	public void setAutomationCustomerKey(String automationCustomerKey) {
		this.automationCustomerKey = automationCustomerKey;
	}
	public String getAutomationInstanceId() {
		return automationInstanceId;
	}
	public void setAutomationInstanceId(String automationInstanceId) {
		this.automationInstanceId = automationInstanceId;
	}
	public String getAutomationInstanceStatus() {
		return automationInstanceStatus;
	}
	public void setAutomationInstanceStatus(String automationInstanceStatus) {
		this.automationInstanceStatus = automationInstanceStatus;
	}
	public String getAutomationName() {
		return automationName;
	}
	public void setAutomationName(String automationName) {
		this.automationName = automationName;
	}
	public String getAutomationType() {
		return automationType;
	}
	public void setAutomationType(String automationType) {
		this.automationType = automationType;
	}
	public String getEventCategoryType() {
		return eventCategoryType;
	}
	public void setEventCategoryType(String eventCategoryType) {
		this.eventCategoryType = eventCategoryType;
	}
	public String getEid() {
		return eid;
	}
	public void setEid(String eid) {
		this.eid = eid;
	}
	public Long getTimestampUTC() {
		return timestampUTC;
	}
	public void setTimestampUTC(Long timestampUTC) {
		this.timestampUTC = timestampUTC;
	}
	public String getMid() {
		return mid;
	}
	public void setMid(String mid) {
		this.mid = mid;
	}
	
}
