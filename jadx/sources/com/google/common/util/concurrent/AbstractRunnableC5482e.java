package com.google.common.util.concurrent;

import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import p546s5.AbstractC8985n;
import p546s5.InterfaceC8976e;

/* JADX INFO: renamed from: com.google.common.util.concurrent.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
abstract class AbstractRunnableC5482e extends AbstractC5496s.a implements Runnable {

    /* JADX INFO: renamed from: a */
    ListenableFuture f21769a;

    /* JADX INFO: renamed from: b */
    Object f21770b;

    /* JADX INFO: renamed from: com.google.common.util.concurrent.e$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class a extends AbstractRunnableC5482e {
        a(ListenableFuture listenableFuture, InterfaceC5488k interfaceC5488k) {
            super(listenableFuture, interfaceC5488k);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.AbstractRunnableC5482e
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public ListenableFuture mo24123t(InterfaceC5488k interfaceC5488k, Object obj) {
            ListenableFuture listenableFutureApply = interfaceC5488k.apply(obj);
            AbstractC8985n.m38506l(listenableFutureApply, "AsyncFunction.apply returned null instead of a Future. Did you mean to return immediateFuture(null)? %s", interfaceC5488k);
            return listenableFutureApply;
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.AbstractRunnableC5482e
        /* JADX INFO: renamed from: w, reason: merged with bridge method [inline-methods] */
        public void mo24124u(ListenableFuture listenableFuture) {
            setFuture(listenableFuture);
        }
    }

    /* JADX INFO: renamed from: com.google.common.util.concurrent.e$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class b extends AbstractRunnableC5482e {
        b(ListenableFuture listenableFuture, InterfaceC8976e interfaceC8976e) {
            super(listenableFuture, interfaceC8976e);
        }

        @Override // com.google.common.util.concurrent.AbstractRunnableC5482e
        /* JADX INFO: renamed from: u */
        void mo24124u(Object obj) {
            set(obj);
        }

        /* JADX INFO: Access modifiers changed from: package-private */
        @Override // com.google.common.util.concurrent.AbstractRunnableC5482e
        /* JADX INFO: renamed from: v, reason: merged with bridge method [inline-methods] */
        public Object mo24123t(InterfaceC8976e interfaceC8976e, Object obj) {
            return interfaceC8976e.apply(obj);
        }
    }

    AbstractRunnableC5482e(ListenableFuture listenableFuture, Object obj) {
        this.f21769a = (ListenableFuture) AbstractC8985n.m38504j(listenableFuture);
        this.f21770b = AbstractC8985n.m38504j(obj);
    }

    /* JADX INFO: renamed from: r */
    static ListenableFuture m24121r(ListenableFuture listenableFuture, InterfaceC5488k interfaceC5488k, Executor executor) {
        AbstractC8985n.m38504j(executor);
        a aVar = new a(listenableFuture, interfaceC5488k);
        listenableFuture.addListener(aVar, AbstractC5470G.m24066d(executor, aVar));
        return aVar;
    }

    /* JADX INFO: renamed from: s */
    static ListenableFuture m24122s(ListenableFuture listenableFuture, InterfaceC8976e interfaceC8976e, Executor executor) {
        AbstractC8985n.m38504j(interfaceC8976e);
        b bVar = new b(listenableFuture, interfaceC8976e);
        listenableFuture.addListener(bVar, AbstractC5470G.m24066d(executor, bVar));
        return bVar;
    }

    @Override // com.google.common.util.concurrent.AbstractC5479b
    protected final void afterDone() {
        maybePropagateCancellationTo(this.f21769a);
        this.f21769a = null;
        this.f21770b = null;
    }

    @Override // com.google.common.util.concurrent.AbstractC5479b
    protected String pendingToString() {
        String string;
        ListenableFuture listenableFuture = this.f21769a;
        Object obj = this.f21770b;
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
        if (obj == null) {
            if (strPendingToString == null) {
                return null;
            }
            String strValueOf2 = String.valueOf(string);
            return strPendingToString.length() != 0 ? strValueOf2.concat(strPendingToString) : new String(strValueOf2);
        }
        String strValueOf3 = String.valueOf(obj);
        StringBuilder sb3 = new StringBuilder(String.valueOf(string).length() + 11 + strValueOf3.length());
        sb3.append(string);
        sb3.append("function=[");
        sb3.append(strValueOf3);
        sb3.append("]");
        return sb3.toString();
    }

    @Override // java.lang.Runnable
    public final void run() {
        ListenableFuture listenableFuture = this.f21769a;
        Object obj = this.f21770b;
        if ((isCancelled() | (listenableFuture == null)) || (obj == null)) {
            return;
        }
        this.f21769a = null;
        if (listenableFuture.isCancelled()) {
            setFuture(listenableFuture);
            return;
        }
        try {
            try {
                Object objMo24123t = mo24123t(obj, AbstractC5502y.m24177d(listenableFuture));
                this.f21770b = null;
                mo24124u(objMo24123t);
            } catch (Throwable th) {
                try {
                    setException(th);
                } finally {
                    this.f21770b = null;
                }
            }
        } catch (Error e10) {
            setException(e10);
        } catch (CancellationException unused) {
            cancel(false);
        } catch (RuntimeException e11) {
            setException(e11);
        } catch (ExecutionException e12) {
            setException(e12.getCause());
        }
    }

    /* JADX INFO: renamed from: t */
    abstract Object mo24123t(Object obj, Object obj2);

    /* JADX INFO: renamed from: u */
    abstract void mo24124u(Object obj);
}
