package net.bombonato.mule.entities;

public class Json {
	
	private String callbackId;
	
	private String verificationKey;
	
	private Automation[] automations;
	

	public Automation[] getAutomations() {
		return automations;
	}

	public void setAutomations(Automation[] automations) {
		this.automations = automations;
	}

	public String getCallbackId() {
		return callbackId;
	}

	public void setCallbackId(String callbackId) {
		this.callbackId = callbackId;
	}

	public String getVerificationKey() {
		return verificationKey;
	}

	public void setVerificationKey(String verificationKey) {
		this.verificationKey = verificationKey;
	}

}
