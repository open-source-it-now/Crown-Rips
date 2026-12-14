package kotlin.coroutines.jvm.internal;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import p462l8.AbstractC8209n;
import p462l8.C8208m;
import p497o8.InterfaceC8486c;
import p512p8.AbstractC8638b;

/* JADX INFO: renamed from: kotlin.coroutines.jvm.internal.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public abstract class AbstractC7992a implements InterfaceC8486c, InterfaceC7996e, Serializable {
    private final InterfaceC8486c completion;

    public AbstractC7992a(InterfaceC8486c interfaceC8486c) {
        this.completion = interfaceC8486c;
    }

    public InterfaceC8486c create(InterfaceC8486c completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        throw new UnsupportedOperationException("create(Continuation) has not been overridden");
    }

    public InterfaceC7996e getCallerFrame() {
        InterfaceC8486c interfaceC8486c = this.completion;
        if (interfaceC8486c instanceof InterfaceC7996e) {
            return (InterfaceC7996e) interfaceC8486c;
        }
        return null;
    }

    public final InterfaceC8486c getCompletion() {
        return this.completion;
    }

    public StackTraceElement getStackTraceElement() {
        return AbstractC7998g.m34590c(this);
    }

    protected abstract Object invokeSuspend(Object obj);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [o8.c] */
    /* JADX WARN: Type inference failed for: r2v4 */
    /* JADX WARN: Type inference failed for: r2v5 */
    @Override // p497o8.InterfaceC8486c
    public final void resumeWith(Object obj) {
        ?? r10 = this;
        while (true) {
            AbstractC7999h.m34592b(r10);
            AbstractC7992a abstractC7992a = (AbstractC7992a) r10;
            InterfaceC8486c interfaceC8486c = abstractC7992a.completion;
            Intrinsics.m34619d(interfaceC8486c);
            try {
                Object objInvokeSuspend = abstractC7992a.invokeSuspend(obj);
                if (objInvokeSuspend == AbstractC8638b.m37196e()) {
                    return;
                } else {
                    obj = C8208m.m35233b(objInvokeSuspend);
                }
            } catch (Throwable th) {
                C8208m.a aVar = C8208m.f31136b;
                obj = C8208m.m35233b(AbstractC8209n.m35241a(th));
            }
            abstractC7992a.releaseIntercepted();
            if (!(interfaceC8486c instanceof AbstractC7992a)) {
                interfaceC8486c.resumeWith(obj);
                return;
            }
            r10 = interfaceC8486c;
        }
    }

    public String toString() {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Continuation at ");
        Object stackTraceElement = getStackTraceElement();
        if (stackTraceElement == null) {
            stackTraceElement = getClass().getName();
        }
        sb2.append(stackTraceElement);
        return sb2.toString();
    }

    public InterfaceC8486c create(Object obj, InterfaceC8486c completion) {
        Intrinsics.checkNotNullParameter(completion, "completion");
        throw new UnsupportedOperationException("create(Any?;Continuation) has not been overridden");
    }

    protected void releaseIntercepted() {
    }
}
