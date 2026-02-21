package week3.day2;

public class APIClient {
	public void  sendRequest() {
	String endpoint;
	System.out.println("String endpoint");
	}
    public void sendRequest(String endpoint, String  requestBody, String  requestStatus) {
    	System.out.println(" String endpoint+  +  requestBody+  +  requestSatus");
    	
    }
    public static void main(String[] args) {
		APIClient API=new APIClient();
		API.sendRequest();
		API.sendRequest(null, null, null);
	}
}
