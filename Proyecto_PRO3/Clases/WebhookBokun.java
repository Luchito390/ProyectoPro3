public class WebhookBokun {
    private String secretKey;
    private String accessKey;

    public WebhookBokun(String secretKey, String accessKey) {
        this.secretKey = secretKey;
        this.accessKey = accessKey;
    }
	  
    public String getSecretKey() {
		return secretKey;
	}
    public void setSecretKey(String secretKey) {
		this.secretKey = secretKey; 
	}
	// --- // 
    public String getAccessKey() {
		return accessKey; 
	}
    public void setAccessKey(String accessKey) { 
		this.accessKey = accessKey; 
	}
	
	// --- // 
	
    public void recibirWebhookPOST(String json) { 
	
	}
    public void encolarTrabajo(String bookingId) { 
	
	}
    public void ejecutarUpsertBooking(String datos) { 
	
	}
}