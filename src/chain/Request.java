package chain;

public class Request {

	private String payload;
	
	private boolean logged;
	
	private boolean authenticated;
	
	private boolean compressed;

	public Request(String payload) {
		super();
		this.payload = payload;
	}

	public String getPayload() {
		return payload;
	}

	public void setPayload(String payload) {
		this.payload = payload;
	}

	public boolean isLogged() {
		return logged;
	}

	public void setLogged(boolean logged) {
		this.logged = logged;
	}

	public boolean isAuthenticated() {
		return authenticated;
	}

	public void setAuthenticated(boolean authenticated) {
		this.authenticated = authenticated;
	}

	public boolean isCompressed() {
		return compressed;
	}

	public void setCompressed(boolean compressed) {
		this.compressed = compressed;
	}

	@Override
	public String toString() {
		return "Request [payload=" + payload + ", logged=" + logged + ", authenticated=" + authenticated
				+ ", compressed=" + compressed + "]";
	}
	
	
}
