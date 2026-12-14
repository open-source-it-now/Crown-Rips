package p025C0;

import java.lang.reflect.InvocationHandler;
import org.chromium.support_lib_boundary.ScriptHandlerBoundaryInterface;
import p013B0.InterfaceC0106b;
import p626yb.AbstractC9469a;

/* JADX INFO: renamed from: C0.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0253i implements InterfaceC0106b {

    /* JADX INFO: renamed from: a */
    private final ScriptHandlerBoundaryInterface f925a;

    private C0253i(ScriptHandlerBoundaryInterface scriptHandlerBoundaryInterface) {
        this.f925a = scriptHandlerBoundaryInterface;
    }

    /* JADX INFO: renamed from: a */
    public static C0253i m970a(InvocationHandler invocationHandler) {
        return new C0253i((ScriptHandlerBoundaryInterface) AbstractC9469a.m40245a(ScriptHandlerBoundaryInterface.class, invocationHandler));
    }
}
