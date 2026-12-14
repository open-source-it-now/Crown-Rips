package androidx.work.impl;

import android.content.Context;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import p073G0.AbstractC0768h;
import p157N0.InterfaceC1675b;
import p157N0.InterfaceC1678e;
import p157N0.InterfaceC1681h;
import p157N0.InterfaceC1684k;
import p157N0.InterfaceC1687n;
import p157N0.InterfaceC1690q;
import p157N0.InterfaceC1693t;
import p516q0.AbstractC8675q;
import p516q0.C8674p;
import p565u0.InterfaceC9093g;
import p565u0.InterfaceC9094h;
import p577v0.C9200f;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class WorkDatabase extends AbstractC8675q {

    /* JADX INFO: renamed from: p */
    private static final long f16090p = TimeUnit.DAYS.toMillis(1);

    /* JADX INFO: renamed from: androidx.work.impl.WorkDatabase$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C3931a implements InterfaceC9094h.c {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ Context f16091a;

        C3931a(Context context) {
            this.f16091a = context;
        }

        @Override // p565u0.InterfaceC9094h.c
        /* JADX INFO: renamed from: a */
        public InterfaceC9094h mo17863a(InterfaceC9094h.b bVar) {
            InterfaceC9094h.b.a aVarM39123a = InterfaceC9094h.b.m39123a(this.f16091a);
            aVarM39123a.m39126c(bVar.f34206b).m39125b(bVar.f34207c).m39127d(true);
            return new C9200f().mo17863a(aVarM39123a.m39124a());
        }
    }

    /* JADX INFO: renamed from: androidx.work.impl.WorkDatabase$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class C3932b extends AbstractC8675q.b {
        C3932b() {
        }

        @Override // p516q0.AbstractC8675q.b
        /* JADX INFO: renamed from: c */
        public void mo17864c(InterfaceC9093g interfaceC9093g) {
            super.mo17864c(interfaceC9093g);
            interfaceC9093g.mo37247D();
            try {
                interfaceC9093g.mo37251L(WorkDatabase.m17855H());
                interfaceC9093g.mo37258s0();
            } finally {
                interfaceC9093g.mo37250J0();
            }
        }
    }

    /* JADX INFO: renamed from: D */
    public static WorkDatabase m17852D(Context context, Executor executor, boolean z10) {
        AbstractC8675q.a aVarM37291a;
        if (z10) {
            aVarM37291a = C8674p.m37293c(context, WorkDatabase.class).m37320c();
        } else {
            aVarM37291a = C8674p.m37291a(context, WorkDatabase.class, AbstractC0768h.m3037d());
            aVarM37291a.m37323f(new C3931a(context));
        }
        return (WorkDatabase) aVarM37291a.m37324g(executor).m37318a(m17853F()).m37319b(AbstractC3934a.f16100a).m37319b(new AbstractC3934a.h(context, 2, 3)).m37319b(AbstractC3934a.f16101b).m37319b(AbstractC3934a.f16102c).m37319b(new AbstractC3934a.h(context, 5, 6)).m37319b(AbstractC3934a.f16103d).m37319b(AbstractC3934a.f16104e).m37319b(AbstractC3934a.f16105f).m37319b(new AbstractC3934a.i(context)).m37319b(new AbstractC3934a.h(context, 10, 11)).m37319b(AbstractC3934a.f16106g).m37322e().m37321d();
    }

    /* JADX INFO: renamed from: F */
    static AbstractC8675q.b m17853F() {
        return new C3932b();
    }

    /* JADX INFO: renamed from: G */
    static long m17854G() {
        return System.currentTimeMillis() - f16090p;
    }

    /* JADX INFO: renamed from: H */
    static String m17855H() {
        return "DELETE FROM workspec WHERE state IN (2, 3, 5) AND (period_start_time + minimum_retention_duration) < " + m17854G() + " AND (SELECT COUNT(*)=0 FROM dependency WHERE     prerequisite_id=id AND     work_spec_id NOT IN         (SELECT id FROM workspec WHERE state IN (2, 3, 5)))";
    }

    /* JADX INFO: renamed from: E */
    public abstract InterfaceC1675b mo17856E();

    /* JADX INFO: renamed from: I */
    public abstract InterfaceC1678e mo17857I();

    /* JADX INFO: renamed from: J */
    public abstract InterfaceC1681h mo17858J();

    /* JADX INFO: renamed from: K */
    public abstract InterfaceC1684k mo17859K();

    /* JADX INFO: renamed from: L */
    public abstract InterfaceC1687n mo17860L();

    /* JADX INFO: renamed from: M */
    public abstract InterfaceC1690q mo17861M();

    /* JADX INFO: renamed from: N */
    public abstract InterfaceC1693t mo17862N();
}
