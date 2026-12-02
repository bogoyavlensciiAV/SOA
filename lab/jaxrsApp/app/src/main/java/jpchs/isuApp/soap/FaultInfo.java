package jpchs.isuApp.soap;

public class FaultInfo {
    private int status;
    private String body;

    public FaultInfo() {}
    public FaultInfo(int status, String body) { this.status = status; this.body = body; }

    public int getStatus() { return status; }
    public void setStatus(int status) { this.status = status; }
    public String getBody() { return body; }
    public void setBody(String body) { this.body = body; }
}