package androidx.work.impl.workers;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.AbstractC3953m;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.utils.futures.C3947c;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.Collections;
import java.util.List;
import p073G0.C0769i;
import p109J0.C1025d;
import p109J0.InterfaceC1024c;
import p157N0.C1689p;
import p181P0.InterfaceC1894a;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class ConstraintTrackingWorker extends ListenableWorker implements InterfaceC1024c {

    /* JADX INFO: renamed from: f */
    private static final String f16223f = AbstractC3953m.m17986f("ConstraintTrkngWrkr");

    /* JADX INFO: renamed from: a */
    private WorkerParameters f16224a;

    /* JADX INFO: renamed from: b */
    final Object f16225b;

    /* JADX INFO: renamed from: c */
    volatile boolean f16226c;

    /* JADX INFO: renamed from: d */
    C3947c f16227d;

    /* JADX INFO: renamed from: e */
    private ListenableWorker f16228e;

    /* JADX INFO: renamed from: androidx.work.impl.workers.ConstraintTrackingWorker$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class RunnableC3948a implements Runnable {
        RunnableC3948a() {
        }

        @Override // java.lang.Runnable
        public void run() {
            ConstraintTrackingWorker.this.m17977e();
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.workers.ConstraintTrackingWorker$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class RunnableC3949b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ListenableFuture f16230a;

        RunnableC3949b(ListenableFuture listenableFuture) {
            this.f16230a = listenableFuture;
        }

        @Override // java.lang.Runnable
        public void run() {
            synchronized (ConstraintTrackingWorker.this.f16225b) {
                try {
                    if (ConstraintTrackingWorker.this.f16226c) {
                        ConstraintTrackingWorker.this.m17976d();
                    } else {
                        ConstraintTrackingWorker.this.f16227d.mo17965q(this.f16230a);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    public ConstraintTrackingWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
        this.f16224a = workerParameters;
        this.f16225b = new Object();
        this.f16226c = false;
        this.f16227d = C3947c.m17973s();
    }

    /* JADX INFO: renamed from: a */
    public WorkDatabase m17974a() {
        return C0769i.m3042o(getApplicationContext()).m3058s();
    }

    @Override // p109J0.InterfaceC1024c
    /* JADX INFO: renamed from: b */
    public void mo3297b(List list) {
        AbstractC3953m.m17984c().mo17987a(f16223f, String.format("Constraints changed for %s", list), new Throwable[0]);
        synchronized (this.f16225b) {
            this.f16226c = true;
        }
    }

    /* JADX INFO: renamed from: c */
    void m17975c() {
        this.f16227d.mo17963o(ListenableWorker.AbstractC3919a.m17776a());
    }

    /* JADX INFO: renamed from: d */
    void m17976d() {
        this.f16227d.mo17963o(ListenableWorker.AbstractC3919a.m17777b());
    }

    /* JADX INFO: renamed from: e */
    void m17977e() {
        String strM17843j = getInputData().m17843j("androidx.work.impl.workers.ConstraintTrackingWorker.ARGUMENT_CLASS_NAME");
        if (TextUtils.isEmpty(strM17843j)) {
            AbstractC3953m.m17984c().mo17988b(f16223f, "No worker to delegate to.", new Throwable[0]);
            m17975c();
            return;
        }
        ListenableWorker listenableWorkerM18015b = getWorkerFactory().m18015b(getApplicationContext(), strM17843j, this.f16224a);
        this.f16228e = listenableWorkerM18015b;
        if (listenableWorkerM18015b == null) {
            AbstractC3953m.m17984c().mo17987a(f16223f, "No worker to delegate to.", new Throwable[0]);
            m17975c();
            return;
        }
        C1689p c1689pMo6526m = m17974a().mo17861M().mo6526m(getId().toString());
        if (c1689pMo6526m == null) {
            m17975c();
            return;
        }
        C1025d c1025d = new C1025d(getApplicationContext(), getTaskExecutor(), this);
        c1025d.m3937d(Collections.singletonList(c1689pMo6526m));
        if (!c1025d.m3936c(getId().toString())) {
            AbstractC3953m.m17984c().mo17987a(f16223f, String.format("Constraints not met for delegate %s. Requesting retry.", strM17843j), new Throwable[0]);
            m17976d();
            return;
        }
        AbstractC3953m.m17984c().mo17987a(f16223f, String.format("Constraints met for delegate %s", strM17843j), new Throwable[0]);
        try {
            ListenableFuture listenableFutureStartWork = this.f16228e.startWork();
            listenableFutureStartWork.addListener(new RunnableC3949b(listenableFutureStartWork), getBackgroundExecutor());
        } catch (Throwable th) {
            AbstractC3953m abstractC3953mM17984c = AbstractC3953m.m17984c();
            String str = f16223f;
            abstractC3953mM17984c.mo17987a(str, String.format("Delegated worker %s threw exception in startWork.", strM17843j), th);
            synchronized (this.f16225b) {
                try {
                    if (this.f16226c) {
                        AbstractC3953m.m17984c().mo17987a(str, "Constraints were unmet, Retrying.", new Throwable[0]);
                        m17976d();
                    } else {
                        m17975c();
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    @Override // androidx.work.ListenableWorker
    public InterfaceC1894a getTaskExecutor() {
        return C0769i.m3042o(getApplicationContext()).m3059t();
    }

    @Override // androidx.work.ListenableWorker
    public boolean isRunInForeground() {
        ListenableWorker listenableWorker = this.f16228e;
        return listenableWorker != null && listenableWorker.isRunInForeground();
    }

    @Override // androidx.work.ListenableWorker
    public void onStopped() {
        super.onStopped();
        ListenableWorker listenableWorker = this.f16228e;
        if (listenableWorker == null || listenableWorker.isStopped()) {
            return;
        }
        this.f16228e.stop();
    }

    @Override // androidx.work.ListenableWorker
    public ListenableFuture startWork() {
        getBackgroundExecutor().execute(new RunnableC3948a());
        return this.f16227d;
    }

    @Override // p109J0.InterfaceC1024c
    /* JADX INFO: renamed from: f */
    public void mo3298f(List list) {
    }
}
