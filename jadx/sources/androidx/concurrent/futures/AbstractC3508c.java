package androidx.concurrent.futures;

import com.google.common.util.concurrent.ListenableFuture;
import java.lang.ref.WeakReference;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;

/* JADX INFO: renamed from: androidx.concurrent.futures.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3508c {

    /* JADX INFO: renamed from: androidx.concurrent.futures.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {

        /* JADX INFO: renamed from: a */
        Object f13066a;

        /* JADX INFO: renamed from: b */
        d f13067b;

        /* JADX INFO: renamed from: c */
        private C3510e f13068c = C3510e.m14244k();

        /* JADX INFO: renamed from: d */
        private boolean f13069d;

        a() {
        }

        /* JADX INFO: renamed from: d */
        private void m14235d() {
            this.f13066a = null;
            this.f13067b = null;
            this.f13068c = null;
        }

        /* JADX INFO: renamed from: a */
        void m14236a() {
            this.f13066a = null;
            this.f13067b = null;
            this.f13068c.set(null);
        }

        /* JADX INFO: renamed from: b */
        public boolean m14237b(Object obj) {
            this.f13069d = true;
            d dVar = this.f13067b;
            boolean z10 = dVar != null && dVar.m14242b(obj);
            if (z10) {
                m14235d();
            }
            return z10;
        }

        /* JADX INFO: renamed from: c */
        public boolean m14238c() {
            this.f13069d = true;
            d dVar = this.f13067b;
            boolean z10 = dVar != null && dVar.m14241a(true);
            if (z10) {
                m14235d();
            }
            return z10;
        }

        /* JADX INFO: renamed from: e */
        public boolean m14239e(Throwable th) {
            this.f13069d = true;
            d dVar = this.f13067b;
            boolean z10 = dVar != null && dVar.m14243c(th);
            if (z10) {
                m14235d();
            }
            return z10;
        }

        protected void finalize() {
            C3510e c3510e;
            d dVar = this.f13067b;
            if (dVar != null && !dVar.isDone()) {
                dVar.m14243c(new b("The completer object was garbage collected - this future would otherwise never complete. The tag was: " + this.f13066a));
            }
            if (this.f13069d || (c3510e = this.f13068c) == null) {
                return;
            }
            c3510e.set(null);
        }
    }

    /* JADX INFO: renamed from: androidx.concurrent.futures.c$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static final class b extends Throwable {
        b(String str) {
            super(str);
        }

        @Override // java.lang.Throwable
        public synchronized Throwable fillInStackTrace() {
            return this;
        }
    }

    /* JADX INFO: renamed from: androidx.concurrent.futures.c$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public interface c {
        /* JADX INFO: renamed from: a */
        Object mo14240a(a aVar);
    }

    /* JADX INFO: renamed from: androidx.concurrent.futures.c$d */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    private static final class d implements ListenableFuture {

        /* JADX INFO: renamed from: a */
        final WeakReference f13070a;

        /* JADX INFO: renamed from: b */
        private final AbstractC3506a f13071b = new a();

        /* JADX INFO: renamed from: androidx.concurrent.futures.c$d$a */
        /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
        class a extends AbstractC3506a {
            a() {
            }

            @Override // androidx.concurrent.futures.AbstractC3506a
            protected String pendingToString() {
                a aVar = (a) d.this.f13070a.get();
                if (aVar == null) {
                    return "Completer object has been garbage collected, future will fail soon";
                }
                return "tag=[" + aVar.f13066a + "]";
            }
        }

        d(a aVar) {
            this.f13070a = new WeakReference(aVar);
        }

        /* JADX INFO: renamed from: a */
        boolean m14241a(boolean z10) {
            return this.f13071b.cancel(z10);
        }

        @Override // com.google.common.util.concurrent.ListenableFuture
        public void addListener(Runnable runnable, Executor executor) {
            this.f13071b.addListener(runnable, executor);
        }

        /* JADX INFO: renamed from: b */
        boolean m14242b(Object obj) {
            return this.f13071b.set(obj);
        }

        /* JADX INFO: renamed from: c */
        boolean m14243c(Throwable th) {
            return this.f13071b.setException(th);
        }

        @Override // java.util.concurrent.Future
        public boolean cancel(boolean z10) {
            a aVar = (a) this.f13070a.get();
            boolean zCancel = this.f13071b.cancel(z10);
            if (zCancel && aVar != null) {
                aVar.m14236a();
            }
            return zCancel;
        }

        @Override // java.util.concurrent.Future
        public Object get() {
            return this.f13071b.get();
        }

        @Override // java.util.concurrent.Future
        public boolean isCancelled() {
            return this.f13071b.isCancelled();
        }

        @Override // java.util.concurrent.Future
        public boolean isDone() {
            return this.f13071b.isDone();
        }

        public String toString() {
            return this.f13071b.toString();
        }

        @Override // java.util.concurrent.Future
        public Object get(long j10, TimeUnit timeUnit) {
            return this.f13071b.get(j10, timeUnit);
        }
    }

    /* JADX INFO: renamed from: a */
    public static ListenableFuture m14234a(c cVar) {
        a aVar = new a();
        d dVar = new d(aVar);
        aVar.f13067b = dVar;
        aVar.f13066a = cVar.getClass();
        try {
            Object objMo14240a = cVar.mo14240a(aVar);
            if (objMo14240a == null) {
                return dVar;
            }
            aVar.f13066a = objMo14240a;
            return dVar;
        } catch (Exception e10) {
            dVar.m14243c(e10);
            return dVar;
        }
    }
}
