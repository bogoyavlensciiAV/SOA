package jpchs.isuApp.soap;

import jakarta.ejb.EJB;
import jakarta.ejb.EJBException;
import jakarta.jws.WebMethod;
import jakarta.jws.WebParam;
import jakarta.jws.WebService;
import jakarta.ws.rs.ProcessingException;
import jakarta.ws.rs.WebApplicationException;
import jakarta.ws.rs.core.Response;
import jpchs.isuApp.ejb.api.IsuService;

@WebService(serviceName = "IsuService", portName = "IsuPort",
        targetNamespace = "http://isu.jpchs/")
public class IsuSoapEndpoint {

    @EJB
    private IsuService service;

    @WebMethod
    public void moveStudents(@WebParam(name = "fromId") long fromId,
                             @WebParam(name = "toId") long toId) throws IsuFault {
        try {
            service.moveStudents(fromId, toId);
        } catch (Exception e) {
            throw toFault(e);
        }
    }

    @WebMethod
    public void changeEduForm(@WebParam(name = "groupId") long groupId,
                              @WebParam(name = "newForm") String newForm) throws IsuFault {
        try {
            service.changeEduForm(groupId, newForm);
        } catch (Exception e) {
            throw toFault(e);
        }
    }

    private IsuFault toFault(Exception e) {
        Throwable t = e;
        while (t instanceof EJBException && t.getCause() != null) {
            t = t.getCause();
        }

        if (t instanceof WebApplicationException wae) {
            Response r = wae.getResponse();
            String body = null;
            if (r.hasEntity()) {
                Object entity = r.getEntity();
                body = entity == null ? null : entity.toString();
            }
            return new IsuFault("Upstream error", new FaultInfo(r.getStatus(), body));
        }
        if (t instanceof ProcessingException) {
            return new IsuFault("Study groups service is unavailable", new FaultInfo(503, null));
        }
        e.printStackTrace();
        return new IsuFault("Internal server error", new FaultInfo(500, null));
    }
}