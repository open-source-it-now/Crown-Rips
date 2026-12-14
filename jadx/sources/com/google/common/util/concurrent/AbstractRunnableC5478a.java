package com.google.common.util.concurrent;

import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import p546s5.AbstractC8985n;
import p546s5.InterfaceC8976e;
import p620y5.AbstractC9392a;
import p620y5.AbstractC9393b;

/* JADX INFO: renamed from: com.google.common.util.concurrent.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractRunnableC5478a extends AbstractC5496s.a implements Runnable {

    /* JADX INFO: renamed from: a */
    ListenableFuture f21740a;

    /* JADX INFO: renamed from: b */
    Class f21741b;

    /* JADX INFO: renamed from: c */
    Object f21742c;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a extends AbstractRunnableC5478a {
        a(ListenableFuture listenableFuture, Class cls, InterfaceC5488k interfaceC5488k) {
            super(listenableFuture, cls, interfaceC5488k);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.AbstractRunnableC5478a
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public ListenableFuture mo24090t(InterfaceC5488k interfaceC5488k, Throwable th) {
            ListenableFuture listenableFutureApply = interfaceC5488k.apply(th);
            AbstractC8985n.m38506l(listenableFutureApply, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", interfaceC5488k);
            return listenableFutureApply;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.AbstractRunnableC5478a
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public void mo24091u(ListenableFuture listenableFuture) {
            setFuture(listenableFuture);
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.a$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b extends AbstractRunnableC5478a {
        b(ListenableFuture listenableFuture, Class cls, InterfaceC8976e interfaceC8976e) {
            super(listenableFuture, cls, interfaceC8976e);
        }

        @Override // com.google.common.util.concurrent.AbstractRunnableC5478a
        /* JADX INFO: renamed from: u */
        void mo24091u(Object obj) {
            set(obj);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.AbstractRunnableC5478a
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public Object mo24090t(InterfaceC8976e interfaceC8976e, Throwable th) {
            return interfaceC8976e.apply(th);
        }
    }

    AbstractRunnableC5478a(ListenableFuture listenableFuture, Class cls, Object obj) {
        this.f21740a = (ListenableFuture) AbstractC8985n.m38504j(listenableFuture);
        this.f21741b = (Class) AbstractC8985n.m38504j(cls);
        this.f21742c = AbstractC8985n.m38504j(obj);
    }

    /* JADX INFO: renamed from: r */
    static ListenableFuture m24088r(ListenableFuture listenableFuture, Class cls, InterfaceC5488k interfaceC5488k, Executor executor) {
        a aVar = new a(listenableFuture, cls, interfaceC5488k);
        listenableFuture.addListener(aVar, AbstractC5470G.m24066d(executor, aVar));
        return aVar;
    }

    /* JADX INFO: renamed from: s */
    static ListenableFuture m24089s(ListenableFuture listenableFuture, Class cls, InterfaceC8976e interfaceC8976e, Executor executor) {
        b bVar = new b(listenableFuture, cls, interfaceC8976e);
        listenableFuture.addListener(bVar, AbstractC5470G.m24066d(executor, bVar));
        return bVar;
    }

    @Override // com.google.common.util.concurrent.AbstractC5479b
    protected final void afterDone() {
        maybePropagateCancellationTo(this.f21740a);
        this.f21740a = null;
        this.f21741b = null;
        this.f21742c = null;
    }

    @Override // com.google.common.util.concurrent.AbstractC5479b
    protected String pendingToString() {
        String string;
        ListenableFuture listenableFuture = this.f21740a;
        Class cls = this.f21741b;
        Object obj = this.f21742c;
        String strPendingToString = super.pendingToString();
        if (listenableFuture != null) {
            String strValueOf = String.valueOf(listenableFuture);
            StringBuilder sb2 = new StringBuilder(strValueOf.length() + 16);
            sb2.append("inputFuture=[");
            sb2.append(strValueOf);
            sb2.append("], ");
            string = sb2.toString();
        } else {
            string = "";
        }
        if (cls == null || obj == null) {
            if (strPendingToString == null) {
                return null;
            }
            String strValueOf2 = String.valueOf(string);
            return strPendingToString.length() != 0 ? strValueOf2.concat(strPendingToString) : new String(strValueOf2);
        }
        String strValueOf3 = String.valueOf(cls);
        String strValueOf4 = String.valueOf(obj);
        StringBuilder sb3 = new StringBuilder(String.valueOf(string).length() + 29 + strValueOf3.length() + strValueOf4.length());
        sb3.append(string);
        sb3.append("exceptionType=[");
        sb3.append(strValueOf3);
        sb3.append("], fallback=[");
        sb3.append(strValueOf4);
        sb3.append("]");
        return sb3.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        Object objM24177d;
        ListenableFuture listenableFuture = this.f21740a;
        Class cls = this.f21741b;
        Object obj = this.f21742c;
        if (((obj == null) || ((listenableFuture == 0) | (cls == null))) || isCancelled()) {
            return;
        }
        this.f21740a = null;
        try {
            th = listenableFuture instanceof AbstractC9392a ? AbstractC9393b.m40029a((AbstractC9392a) listenableFuture) : null;
            objM24177d = th == null ? AbstractC5502y.m24177d(listenableFuture) : null;
        } catch (ExecutionException e10) {
            Throwable cause = e10.getCause();
            if (cause == null) {
                String strValueOf = String.valueOf(listenableFuture.getClass());
                String strValueOf2 = String.valueOf(e10.getClass());
                StringBuilder sb2 = new StringBuilder(strValueOf.length() + 35 + strValueOf2.length());
                sb2.append("Future type ");
                sb2.append(strValueOf);
                sb2.append(" threw ");
                sb2.append(strValueOf2);
                sb2.append(" without a cause");
                cause = new NullPointerException(sb2.toString());
            }
            th = cause;
        } catch (Throwable th) {
            th = th;
        }
        if (th == null) {
            set(AbstractC5471H.m24070a(objM24177d));
            return;
        }
        if (!AbstractC5473J.m24073a(th, cls)) {
            setFuture(listenableFuture);
            return;
        }
        try {
            Object objMo24090t = mo24090t(obj, th);
            this.f21741b = null;
            this.f21742c = null;
            mo24091u(objMo24090t);
        } catch (Throwable th2) {
            try {
                setException(th2);
            } finally {
                this.f21741b = null;
                this.f21742c = null;
            }
        }
    }

    /* JADX INFO: renamed from: t */
    abstract Object mo24090t(Object obj, Throwable th);

    /* JADX INFO: renamed from: u */
    abstract void mo24091u(Object obj);
}
