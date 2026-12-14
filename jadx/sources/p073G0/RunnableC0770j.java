package p073G0;

import android.content.Context;
import androidx.work.AbstractC3951k;
import androidx.work.AbstractC3953m;
import androidx.work.C3923b;
import androidx.work.C3926e;
import androidx.work.EnumC3963w;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import androidx.work.impl.utils.futures.C3947c;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import p145M0.InterfaceC1459a;
import p157N0.C1689p;
import p157N0.InterfaceC1675b;
import p157N0.InterfaceC1690q;
import p157N0.InterfaceC1693t;
import p169O0.AbstractC1769g;
import p169O0.C1777o;
import p169O0.C1778p;
import p169O0.RunnableC1776n;
import p181P0.InterfaceC1894a;

/* JADX INFO: renamed from: G0.j */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class RunnableC0770j implements Runnable {

    /* JADX INFO: renamed from: z */
    static final String f2494z = AbstractC3953m.m17986f("WorkerWrapper");

    /* JADX INFO: renamed from: a */
    Context f2495a;

    /* JADX INFO: renamed from: b */
    private String f2496b;

    /* JADX INFO: renamed from: c */
    private List f2497c;

    /* JADX INFO: renamed from: d */
    private WorkerParameters.C3921a f2498d;

    /* JADX INFO: renamed from: e */
    C1689p f2499e;

    /* JADX INFO: renamed from: f */
    ListenableWorker f2500f;

    /* JADX INFO: renamed from: i */
    InterfaceC1894a f2501i;

    /* JADX INFO: renamed from: o */
    private C3923b f2503o;

    /* JADX INFO: renamed from: p */
    private InterfaceC1459a f2504p;

    /* JADX INFO: renamed from: q */
    private WorkDatabase f2505q;

    /* JADX INFO: renamed from: r */
    private InterfaceC1690q f2506r;

    /* JADX INFO: renamed from: s */
    private InterfaceC1675b f2507s;

    /* JADX INFO: renamed from: t */
    private InterfaceC1693t f2508t;

    /* JADX INFO: renamed from: u */
    private List f2509u;

    /* JADX INFO: renamed from: v */
    private String f2510v;

    /* JADX INFO: renamed from: y */
    private volatile boolean f2513y;

    /* JADX INFO: renamed from: n */
    ListenableWorker.AbstractC3919a f2502n = ListenableWorker.AbstractC3919a.m17776a();

    /* JADX INFO: renamed from: w */
    C3947c f2511w = C3947c.m17973s();

    /* JADX INFO: renamed from: x */
    ListenableFuture f2512x = null;

    /* JADX INFO: renamed from: G0.j$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ ListenableFuture f2514a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ C3947c f2515b;

        a(ListenableFuture listenableFuture, C3947c c3947c) {
            this.f2514a = listenableFuture;
            this.f2515b = c3947c;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                this.f2514a.get();
                AbstractC3953m.m17984c().mo17987a(RunnableC0770j.f2494z, String.format("Starting work for %s", RunnableC0770j.this.f2499e.f5521c), new Throwable[0]);
                RunnableC0770j runnableC0770j = RunnableC0770j.this;
                runnableC0770j.f2512x = runnableC0770j.f2500f.startWork();
                this.f2515b.mo17965q(RunnableC0770j.this.f2512x);
            } catch (Throwable th) {
                this.f2515b.mo17964p(th);
            }
        }
    }

    /* JADX INFO: renamed from: G0.j$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class b implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C3947c f2517a;

        /* JADX INFO: renamed from: b */
        final /* synthetic */ String f2518b;

        b(C3947c c3947c, String str) {
            this.f2517a = c3947c;
            this.f2518b = str;
        }

        @Override // java.lang.Runnable
        public void run() {
            try {
                ListenableWorker.AbstractC3919a abstractC3919a = (ListenableWorker.AbstractC3919a) this.f2517a.get();
                if (abstractC3919a == null) {
                    AbstractC3953m.m17984c().mo17988b(RunnableC0770j.f2494z, String.format("%s returned a null result. Treating it as a failure.", RunnableC0770j.this.f2499e.f5521c), new Throwable[0]);
                } else {
                    AbstractC3953m.m17984c().mo17987a(RunnableC0770j.f2494z, String.format("%s returned a %s result.", RunnableC0770j.this.f2499e.f5521c, abstractC3919a), new Throwable[0]);
                    RunnableC0770j.this.f2502n = abstractC3919a;
                }
            } catch (InterruptedException | ExecutionException e10) {
                AbstractC3953m.m17984c().mo17988b(RunnableC0770j.f2494z, String.format("%s failed because it threw an exception/error", this.f2518b), e10);
            } catch (CancellationException e11) {
                AbstractC3953m.m17984c().mo17989d(RunnableC0770j.f2494z, String.format("%s was cancelled", this.f2518b), e11);
            } finally {
                RunnableC0770j.this.m3078f();
            }
        }
    }

    /* JADX INFO: renamed from: G0.j$c */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static class c {

        /* JADX INFO: renamed from: a */
        Context f2520a;

        /* JADX INFO: renamed from: b */
        ListenableWorker f2521b;

        /* JADX INFO: renamed from: c */
        InterfaceC1459a f2522c;

        /* JADX INFO: renamed from: d */
        InterfaceC1894a f2523d;

        /* JADX INFO: renamed from: e */
        C3923b f2524e;

        /* JADX INFO: renamed from: f */
        WorkDatabase f2525f;

        /* JADX INFO: renamed from: g */
        String f2526g;

        /* JADX INFO: renamed from: h */
        List f2527h;

        /* JADX INFO: renamed from: i */
        WorkerParameters.C3921a f2528i = new WorkerParameters.C3921a();

        public c(Context context, C3923b c3923b, InterfaceC1894a interfaceC1894a, InterfaceC1459a interfaceC1459a, WorkDatabase workDatabase, String str) {
            this.f2520a = context.getApplicationContext();
            this.f2523d = interfaceC1894a;
            this.f2522c = interfaceC1459a;
            this.f2524e = c3923b;
            this.f2525f = workDatabase;
            this.f2526g = str;
        }

        /* JADX INFO: renamed from: a */
        public RunnableC0770j m3080a() {
            return new RunnableC0770j(this);
        }

        /* JADX INFO: renamed from: b */
        public c m3081b(WorkerParameters.C3921a c3921a) {
            if (c3921a != null) {
                this.f2528i = c3921a;
            }
            return this;
        }

        /* JADX INFO: renamed from: c */
        public c m3082c(List list) {
            this.f2527h = list;
            return this;
        }
    }

    RunnableC0770j(c cVar) {
        this.f2495a = cVar.f2520a;
        this.f2501i = cVar.f2523d;
        this.f2504p = cVar.f2522c;
        this.f2496b = cVar.f2526g;
        this.f2497c = cVar.f2527h;
        this.f2498d = cVar.f2528i;
        this.f2500f = cVar.f2521b;
        this.f2503o = cVar.f2524e;
        WorkDatabase workDatabase = cVar.f2525f;
        this.f2505q = workDatabase;
        this.f2506r = workDatabase.mo17861M();
        this.f2507s = this.f2505q.mo17856E();
        this.f2508t = this.f2505q.mo17862N();
    }

    /* JADX INFO: renamed from: a */
    private String m3065a(List list) {
        StringBuilder sb2 = new StringBuilder("Work [ id=");
        sb2.append(this.f2496b);
        sb2.append(", tags={ ");
        Iterator it = list.iterator();
        boolean z10 = true;
        while (it.hasNext()) {
            String str = (String) it.next();
            if (z10) {
                z10 = false;
            } else {
                sb2.append(", ");
            }
            sb2.append(str);
        }
        sb2.append(" } ]");
        return sb2.toString();
    }

    /* JADX INFO: renamed from: c */
    private void m3066c(ListenableWorker.AbstractC3919a abstractC3919a) {
        if (abstractC3919a instanceof ListenableWorker.AbstractC3919a.c) {
            AbstractC3953m.m17984c().mo17989d(f2494z, String.format("Worker result SUCCESS for %s", this.f2510v), new Throwable[0]);
            if (this.f2499e.m6511d()) {
                m3069h();
                return;
            } else {
                m3073m();
                return;
            }
        }
        if (abstractC3919a instanceof ListenableWorker.AbstractC3919a.b) {
            AbstractC3953m.m17984c().mo17989d(f2494z, String.format("Worker result RETRY for %s", this.f2510v), new Throwable[0]);
            m3068g();
            return;
        }
        AbstractC3953m.m17984c().mo17989d(f2494z, String.format("Worker result FAILURE for %s", this.f2510v), new Throwable[0]);
        if (this.f2499e.m6511d()) {
            m3069h();
        } else {
            m3079l();
        }
    }

    /* JADX INFO: renamed from: e */
    private void m3067e(String str) {
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            if (this.f2506r.mo6525l(str2) != EnumC3963w.CANCELLED) {
                this.f2506r.mo6515b(EnumC3963w.FAILED, str2);
            }
            linkedList.addAll(this.f2507s.mo6486a(str2));
        }
    }

    /* JADX INFO: renamed from: g */
    private void m3068g() {
        this.f2505q.m37303e();
        try {
            this.f2506r.mo6515b(EnumC3963w.ENQUEUED, this.f2496b);
            this.f2506r.mo6530q(this.f2496b, System.currentTimeMillis());
            this.f2506r.mo6516c(this.f2496b, -1L);
            this.f2505q.m37300B();
        } finally {
            this.f2505q.m37305i();
            m3070i(true);
        }
    }

    /* JADX INFO: renamed from: h */
    private void m3069h() {
        this.f2505q.m37303e();
        try {
            this.f2506r.mo6530q(this.f2496b, System.currentTimeMillis());
            this.f2506r.mo6515b(EnumC3963w.ENQUEUED, this.f2496b);
            this.f2506r.mo6527n(this.f2496b);
            this.f2506r.mo6516c(this.f2496b, -1L);
            this.f2505q.m37300B();
        } finally {
            this.f2505q.m37305i();
            m3070i(false);
        }
    }

    /* JADX INFO: renamed from: i */
    private void m3070i(boolean z10) {
        ListenableWorker listenableWorker;
        this.f2505q.m37303e();
        try {
            if (!this.f2505q.mo17861M().mo6523j()) {
                AbstractC1769g.m6998a(this.f2495a, RescheduleReceiver.class, false);
            }
            if (z10) {
                this.f2506r.mo6515b(EnumC3963w.ENQUEUED, this.f2496b);
                this.f2506r.mo6516c(this.f2496b, -1L);
            }
            if (this.f2499e != null && (listenableWorker = this.f2500f) != null && listenableWorker.isRunInForeground()) {
                this.f2504p.mo3006b(this.f2496b);
            }
            this.f2505q.m37300B();
            this.f2505q.m37305i();
            this.f2511w.mo17963o(Boolean.valueOf(z10));
        } catch (Throwable th) {
            this.f2505q.m37305i();
            throw th;
        }
    }

    /* JADX INFO: renamed from: j */
    private void m3071j() {
        EnumC3963w enumC3963wMo6525l = this.f2506r.mo6525l(this.f2496b);
        if (enumC3963wMo6525l == EnumC3963w.RUNNING) {
            AbstractC3953m.m17984c().mo17987a(f2494z, String.format("Status for %s is RUNNING;not doing any work and rescheduling for later execution", this.f2496b), new Throwable[0]);
            m3070i(true);
        } else {
            AbstractC3953m.m17984c().mo17987a(f2494z, String.format("Status for %s is %s; not doing any work", this.f2496b, enumC3963wMo6525l), new Throwable[0]);
            m3070i(false);
        }
    }

    /* JADX INFO: renamed from: k */
    private void m3072k() {
        C3926e c3926eMo17775b;
        if (m3074n()) {
            return;
        }
        this.f2505q.m37303e();
        try {
            C1689p c1689pMo6526m = this.f2506r.mo6526m(this.f2496b);
            this.f2499e = c1689pMo6526m;
            if (c1689pMo6526m == null) {
                AbstractC3953m.m17984c().mo17988b(f2494z, String.format("Didn't find WorkSpec for id %s", this.f2496b), new Throwable[0]);
                m3070i(false);
                this.f2505q.m37300B();
                this.f2505q.m37305i();
                return;
            }
            if (c1689pMo6526m.f5520b != EnumC3963w.ENQUEUED) {
                m3071j();
                this.f2505q.m37300B();
                AbstractC3953m.m17984c().mo17987a(f2494z, String.format("%s is not in ENQUEUED state. Nothing more to do.", this.f2499e.f5521c), new Throwable[0]);
                this.f2505q.m37305i();
                return;
            }
            if (c1689pMo6526m.m6511d() || this.f2499e.m6510c()) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                C1689p c1689p = this.f2499e;
                if (c1689p.f5532n != 0 && jCurrentTimeMillis < c1689p.m6508a()) {
                    AbstractC3953m.m17984c().mo17987a(f2494z, String.format("Delaying execution for %s because it is being executed before schedule.", this.f2499e.f5521c), new Throwable[0]);
                    m3070i(true);
                    this.f2505q.m37300B();
                    this.f2505q.m37305i();
                    return;
                }
            }
            this.f2505q.m37300B();
            this.f2505q.m37305i();
            if (this.f2499e.m6511d()) {
                c3926eMo17775b = this.f2499e.f5523e;
            } else {
                AbstractC3951k abstractC3951kM17983b = this.f2503o.m17800f().m17983b(this.f2499e.f5522d);
                if (abstractC3951kM17983b == null) {
                    AbstractC3953m.m17984c().mo17988b(f2494z, String.format("Could not create Input Merger %s", this.f2499e.f5522d), new Throwable[0]);
                    m3079l();
                    return;
                } else {
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(this.f2499e.f5523e);
                    arrayList.addAll(this.f2506r.mo6528o(this.f2496b));
                    c3926eMo17775b = abstractC3951kM17983b.mo17775b(arrayList);
                }
            }
            WorkerParameters workerParameters = new WorkerParameters(UUID.fromString(this.f2496b), c3926eMo17775b, this.f2509u, this.f2498d, this.f2499e.f5529k, this.f2503o.m17799e(), this.f2501i, this.f2503o.m17807m(), new C1778p(this.f2505q, this.f2501i), new C1777o(this.f2505q, this.f2504p, this.f2501i));
            if (this.f2500f == null) {
                this.f2500f = this.f2503o.m17807m().m18015b(this.f2495a, this.f2499e.f5521c, workerParameters);
            }
            ListenableWorker listenableWorker = this.f2500f;
            if (listenableWorker == null) {
                AbstractC3953m.m17984c().mo17988b(f2494z, String.format("Could not create Worker %s", this.f2499e.f5521c), new Throwable[0]);
                m3079l();
                return;
            }
            if (listenableWorker.isUsed()) {
                AbstractC3953m.m17984c().mo17988b(f2494z, String.format("Received an already-used Worker %s; WorkerFactory should return new instances", this.f2499e.f5521c), new Throwable[0]);
                m3079l();
                return;
            }
            this.f2500f.setUsed();
            if (!m3075o()) {
                m3071j();
                return;
            }
            if (m3074n()) {
                return;
            }
            C3947c c3947cM17973s = C3947c.m17973s();
            RunnableC1776n runnableC1776n = new RunnableC1776n(this.f2495a, this.f2499e, this.f2500f, workerParameters.m17784b(), this.f2501i);
            this.f2501i.mo7359a().execute(runnableC1776n);
            ListenableFuture listenableFutureM7008a = runnableC1776n.m7008a();
            listenableFutureM7008a.addListener(new a(listenableFutureM7008a, c3947cM17973s), this.f2501i.mo7359a());
            c3947cM17973s.addListener(new b(c3947cM17973s, this.f2510v), this.f2501i.getBackgroundExecutor());
        } catch (Throwable th) {
            this.f2505q.m37305i();
            throw th;
        }
    }

    /* JADX INFO: renamed from: m */
    private void m3073m() {
        this.f2505q.m37303e();
        try {
            this.f2506r.mo6515b(EnumC3963w.SUCCEEDED, this.f2496b);
            this.f2506r.mo6521h(this.f2496b, ((ListenableWorker.AbstractC3919a.c) this.f2502n).m17781e());
            long jCurrentTimeMillis = System.currentTimeMillis();
            for (String str : this.f2507s.mo6486a(this.f2496b)) {
                if (this.f2506r.mo6525l(str) == EnumC3963w.BLOCKED && this.f2507s.mo6488c(str)) {
                    AbstractC3953m.m17984c().mo17989d(f2494z, String.format("Setting status to enqueued for %s", str), new Throwable[0]);
                    this.f2506r.mo6515b(EnumC3963w.ENQUEUED, str);
                    this.f2506r.mo6530q(str, jCurrentTimeMillis);
                }
            }
            this.f2505q.m37300B();
        } finally {
            this.f2505q.m37305i();
            m3070i(false);
        }
    }

    /* JADX INFO: renamed from: n */
    private boolean m3074n() {
        if (!this.f2513y) {
            return false;
        }
        AbstractC3953m.m17984c().mo17987a(f2494z, String.format("Work interrupted for %s", this.f2510v), new Throwable[0]);
        EnumC3963w enumC3963wMo6525l = this.f2506r.mo6525l(this.f2496b);
        if (enumC3963wMo6525l == null) {
            m3070i(false);
        } else {
            m3070i(!enumC3963wMo6525l.m18000a());
        }
        return true;
    }

    /* JADX INFO: renamed from: o */
    private boolean m3075o() {
        boolean z10;
        this.f2505q.m37303e();
        try {
            if (this.f2506r.mo6525l(this.f2496b) == EnumC3963w.ENQUEUED) {
                this.f2506r.mo6515b(EnumC3963w.RUNNING, this.f2496b);
                this.f2506r.mo6529p(this.f2496b);
                z10 = true;
            } else {
                z10 = false;
            }
            this.f2505q.m37300B();
            return z10;
        } finally {
            this.f2505q.m37305i();
        }
    }

    /* JADX INFO: renamed from: b */
    public ListenableFuture m3076b() {
        return this.f2511w;
    }

    /* JADX INFO: renamed from: d */
    public void m3077d() {
        boolean zIsDone;
        this.f2513y = true;
        m3074n();
        ListenableFuture listenableFuture = this.f2512x;
        if (listenableFuture != null) {
            zIsDone = listenableFuture.isDone();
            this.f2512x.cancel(true);
        } else {
            zIsDone = false;
        }
        ListenableWorker listenableWorker = this.f2500f;
        if (listenableWorker != null && !zIsDone) {
            listenableWorker.stop();
        } else {
            AbstractC3953m.m17984c().mo17987a(f2494z, String.format("WorkSpec %s is already done. Not interrupting.", this.f2499e), new Throwable[0]);
        }
    }

    /* JADX INFO: renamed from: f */
    void m3078f() {
        if (!m3074n()) {
            this.f2505q.m37303e();
            try {
                EnumC3963w enumC3963wMo6525l = this.f2506r.mo6525l(this.f2496b);
                this.f2505q.mo17860L().mo6504a(this.f2496b);
                if (enumC3963wMo6525l == null) {
                    m3070i(false);
                } else if (enumC3963wMo6525l == EnumC3963w.RUNNING) {
                    m3066c(this.f2502n);
                } else if (!enumC3963wMo6525l.m18000a()) {
                    m3068g();
                }
                this.f2505q.m37300B();
                this.f2505q.m37305i();
            } catch (Throwable th) {
                this.f2505q.m37305i();
                throw th;
            }
        }
        List list = this.f2497c;
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                ((InterfaceC0765e) it.next()).mo3019e(this.f2496b);
            }
            AbstractC0766f.m3021b(this.f2503o, this.f2505q, this.f2497c);
        }
    }

    /* JADX INFO: renamed from: l */
    void m3079l() {
        this.f2505q.m37303e();
        try {
            m3067e(this.f2496b);
            this.f2506r.mo6521h(this.f2496b, ((ListenableWorker.AbstractC3919a.a) this.f2502n).m17780e());
            this.f2505q.m37300B();
        } finally {
            this.f2505q.m37305i();
            m3070i(false);
        }
    }

    @Override // java.lang.Runnable
    public void run() {
        List listMo6535a = this.f2508t.mo6535a(this.f2496b);
        this.f2509u = listMo6535a;
        this.f2510v = m3065a(listMo6535a);
        m3072k();
    }
}
