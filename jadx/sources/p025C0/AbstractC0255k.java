package p025C0;

import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.WebMessageBoundaryInterface;
import org.chromium.support_lib_boundary.WebMessagePayloadBoundaryInterface;
import p013B0.AbstractC0108d;
import p013B0.C0107c;
import p626yb.AbstractC9469a;

/* JADX INFO: renamed from: C0.k */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0255k implements WebMessageBoundaryInterface {

    /* JADX INFO: renamed from: a */
    private static final String[] f929a = {"WEB_MESSAGE_ARRAY_BUFFER"};

    /* JADX INFO: renamed from: a */
    private static AbstractC0108d[] m971a(InvocationHandler[] invocationHandlerArr) {
        AbstractC0108d[] abstractC0108dArr = new AbstractC0108d[invocationHandlerArr.length];
        for (int i10 = 0; i10 < invocationHandlerArr.length; i10++) {
            abstractC0108dArr[i10] = new C0257m(invocationHandlerArr[i10]);
        }
        return abstractC0108dArr;
    }

    /* JADX INFO: renamed from: b */
    public static C0107c m972b(WebMessageBoundaryInterface webMessageBoundaryInterface) {
        AbstractC0108d[] abstractC0108dArrM971a = m971a(webMessageBoundaryInterface.getPorts());
        if (!AbstractC0260p.f937C.mo964c()) {
            return new C0107c(webMessageBoundaryInterface.getData(), abstractC0108dArrM971a);
        }
        WebMessagePayloadBoundaryInterface webMessagePayloadBoundaryInterface = (WebMessagePayloadBoundaryInterface) AbstractC9469a.m40245a(WebMessagePayloadBoundaryInterface.class, webMessageBoundaryInterface.getMessagePayload());
        int type = webMessagePayloadBoundaryInterface.getType();
        if (type == 0) {
            return new C0107c(webMessagePayloadBoundaryInterface.getAsString(), abstractC0108dArrM971a);
        }
        if (type != 1) {
            return null;
        }
        return new C0107c(webMessagePayloadBoundaryInterface.getAsArrayBuffer(), abstractC0108dArrM971a);
    }
}
