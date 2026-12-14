package p025C0;

import java.lang.reflect.InvocationHandler;
import java.util.concurrent.Callable;
import org.chromium.support_lib_boundary.JsReplyProxyBoundaryInterface;
import p013B0.AbstractC0105a;
import p626yb.AbstractC9469a;

/* JADX INFO: renamed from: C0.h */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0252h extends AbstractC0105a {

    /* JADX INFO: renamed from: a */
    private final JsReplyProxyBoundaryInterface f924a;

    public C0252h(JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface) {
        this.f924a = jsReplyProxyBoundaryInterface;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m968a(JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface) {
        return new C0252h(jsReplyProxyBoundaryInterface);
    }

    /* JADX INFO: renamed from: b */
    public static C0252h m969b(InvocationHandler invocationHandler) {
        final JsReplyProxyBoundaryInterface jsReplyProxyBoundaryInterface = (JsReplyProxyBoundaryInterface) AbstractC9469a.m40245a(JsReplyProxyBoundaryInterface.class, invocationHandler);
        return (C0252h) jsReplyProxyBoundaryInterface.getOrCreatePeer(new Callable() { // from class: C0.g
            @Override // java.util.concurrent.Callable
            public final Object call() {
                return C0252h.m968a(jsReplyProxyBoundaryInterface);
            }
        });
    }
}
