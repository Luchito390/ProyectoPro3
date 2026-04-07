public class API_Bokun {
    private String endpointURL;
    private String webhookSecret;

    public API_Bokun(String endpointURL, String webhookSecret) {
        this.endpointURL = endpointURL;
        this.webhookSecret = webhookSecret;
    }

    // --- //
    public String getEndpointURL() {
		return endpointURL; 
	}
    public void setEndpointURL(String endpointURL) { 
		this.endpointURL = endpointURL; 
	}
	// --- //
    public String getWebhookSecret() { 
		return webhookSecret; 
	}
    public void setWebhookSecret(String webhookSecret) { 
		this.webhookSecret = webhookSecret; 
	}

	// --- //

    public void recibirNotificacionPOST(String payloadJSON) {

    }

    public void procesarSolicitud(String datosJSON) {

    }
}