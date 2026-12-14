package com.optimove.android.optistream;

import com.google.gson.C5671d;
import com.optimove.android.main.sdk_configs.configs.OptitrackConfigs;
import com.optimove.android.optistream.C5886b;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import org.json.JSONArray;
import org.json.JSONObject;
import p282X5.C2825d;
import p369e6.C6168a;
import p383f6.AbstractC6483d;
import p396g6.RunnableC6683b;

/* JADX INFO: renamed from: com.optimove.android.optistream.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C5886b implements C2825d.b {

    /* JADX INFO: renamed from: a */
    private C6168a f22542a;

    /* JADX INFO: renamed from: b */
    private C2825d f22543b;

    /* JADX INFO: renamed from: c */
    private InterfaceC5887c f22544c;

    /* JADX INFO: renamed from: d */
    private OptitrackConfigs f22545d;

    /* JADX INFO: renamed from: g */
    private ScheduledFuture f22548g;

    /* JADX INFO: renamed from: h */
    private boolean f22549h = false;

    /* JADX INFO: renamed from: i */
    private boolean f22550i = false;

    /* JADX INFO: renamed from: e */
    private ScheduledExecutorService f22546e = Executors.newSingleThreadScheduledExecutor();

    /* JADX INFO: renamed from: f */
    private C5671d f22547f = new C5671d();

    public C5886b(C6168a c6168a, C2825d c2825d, InterfaceC5887c interfaceC5887c, OptitrackConfigs optitrackConfigs) {
        this.f22542a = c6168a;
        this.f22543b = c2825d;
        this.f22544c = interfaceC5887c;
        this.f22545d = optitrackConfigs;
    }

    /* JADX INFO: renamed from: c */
    public static /* synthetic */ void m25153c(C5886b c5886b, InterfaceC5887c.a aVar) {
        c5886b.f22544c.mo25149c(aVar.m25162b());
        c5886b.f22549h = false;
        c5886b.m25157g();
    }

    /* JADX INFO: renamed from: d */
    public static /* synthetic */ void m25154d(final C5886b c5886b, final InterfaceC5887c.a aVar, String str) {
        c5886b.getClass();
        try {
            c5886b.f22546e.submit(new Runnable() { // from class: g6.e
                @Override // java.lang.Runnable
                public final void run() {
                    C5886b.m25153c(this.f26175a, aVar);
                }
            });
        } catch (Throwable th) {
            AbstractC6483d.m27584c("Error while submitting a command - %s", th.getMessage());
        }
    }

    /* JADX INFO: renamed from: e */
    public static /* synthetic */ void m25155e(C5886b c5886b, Exception exc) {
        c5886b.getClass();
        AbstractC6483d.m27584c("Events dispatching failed - %s", exc.getMessage());
        c5886b.f22549h = false;
        c5886b.m25159j();
    }

    /* JADX INFO: renamed from: f */
    public static /* synthetic */ void m25156f(C5886b c5886b, List list) {
        c5886b.getClass();
        Iterator it = list.iterator();
        boolean z10 = false;
        while (it.hasNext()) {
            OptistreamEvent optistreamEvent = (OptistreamEvent) it.next();
            c5886b.f22544c.mo25151h(c5886b.f22547f.m24335r(optistreamEvent));
            if (optistreamEvent.m25128b().m25148a()) {
                z10 = true;
            }
        }
        if (z10) {
            ScheduledFuture scheduledFuture = c5886b.f22548g;
            if (scheduledFuture != null) {
                scheduledFuture.cancel(false);
            }
            c5886b.m25157g();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: g */
    public void m25157g() {
        if (this.f22549h) {
            return;
        }
        final InterfaceC5887c.a aVarMo25150g = this.f22544c.mo25150g(100);
        if (aVarMo25150g == null) {
            m25159j();
            return;
        }
        List listM25161a = aVarMo25150g.m25161a();
        if (listM25161a == null || listM25161a.isEmpty()) {
            this.f22549h = false;
            m25159j();
            return;
        }
        try {
            JSONArray jSONArray = new JSONArray();
            Iterator it = listM25161a.iterator();
            while (it.hasNext()) {
                jSONArray.put(new JSONObject((String) it.next()));
            }
            this.f22549h = true;
            this.f22542a.m26456f(this.f22545d.m25080b(), jSONArray.toString()).m26460b(new C6168a.b() { // from class: g6.c
                @Override // p369e6.C6168a.b
                /* JADX INFO: renamed from: a */
                public final void mo25066a(Exception exc) {
                    C5886b.m25155e(this.f26172a, exc);
                }
            }).m26461d(new C6168a.e() { // from class: g6.d
                @Override // p369e6.C6168a.e
                /* JADX INFO: renamed from: a */
                public final void mo25065a(Object obj) {
                    C5886b.m25154d(this.f26173a, aVarMo25150g, (String) obj);
                }
            }).mo26458c();
        } catch (Throwable th) {
            this.f22549h = false;
            AbstractC6483d.m27584c("Events dispatching failed - %s", th.getMessage());
        }
    }

    /* JADX INFO: renamed from: h */
    private synchronized void m25158h() {
        if (!this.f22550i) {
            this.f22550i = true;
            this.f22543b.m11049b(this);
            m25159j();
        }
    }

    /* JADX INFO: renamed from: j */
    private void m25159j() {
        try {
            this.f22548g = this.f22546e.schedule(new RunnableC6683b(this), 30L, TimeUnit.SECONDS);
        } catch (Throwable th) {
            AbstractC6483d.m27584c("Failed to schedule another dispatch - %s", th.getMessage());
        }
    }

    @Override // p282X5.C2825d.b
    /* JADX INFO: renamed from: a */
    public void mo11051a() {
        ScheduledFuture scheduledFuture = this.f22548g;
        if (scheduledFuture != null) {
            scheduledFuture.cancel(false);
        }
        try {
            this.f22546e.submit(new RunnableC6683b(this));
        } catch (Throwable th) {
            AbstractC6483d.m27584c("Error while submitting a dispatch command - %s", th.getMessage());
        }
    }

    /* JADX INFO: renamed from: i */
    public void m25160i(final List list) {
        m25158h();
        try {
            this.f22546e.submit(new Runnable() { // from class: g6.a
                @Override // java.lang.Runnable
                public final void run() {
                    C5886b.m25156f(this.f26169a, list);
                }
            });
        } catch (Throwable th) {
            AbstractC6483d.m27584c("Error while submitting a command - %s", th.getMessage());
        }
    }
}
