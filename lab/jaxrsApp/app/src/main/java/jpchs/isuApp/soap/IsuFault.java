package jpchs.isuApp.soap;

import jakarta.xml.ws.WebFault;

@WebFault(name = "IsuFault", targetNamespace = "http://isu.jpchs/")
public class IsuFault extends Exception {
    private final FaultInfo faultInfo;

    public IsuFault(String message, FaultInfo faultInfo) {
        super(message);
        this.faultInfo = faultInfo;
    }

    public FaultInfo getFaultInfo() { return faultInfo; }
}