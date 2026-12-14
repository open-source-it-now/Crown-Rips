package p169O0;

import androidx.work.AbstractC3953m;
import androidx.work.EnumC3963w;
import androidx.work.impl.WorkDatabase;
import p073G0.C0764d;
import p073G0.C0769i;
import p157N0.InterfaceC1690q;

/* JADX INFO: renamed from: O0.l */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class RunnableC1774l implements Runnable {

    /* JADX INFO: renamed from: d */
    private static final String f5849d = AbstractC3953m.m17986f("StopWorkRunnable");

    /* JADX INFO: renamed from: a */
    private final C0769i f5850a;

    /* JADX INFO: renamed from: b */
    private final String f5851b;

    /* JADX INFO: renamed from: c */
    private final boolean f5852c;

    public RunnableC1774l(C0769i c0769i, String str, boolean z10) {
        this.f5850a = c0769i;
        this.f5851b = str;
        this.f5852c = z10;
    }

    @Override // java.lang.Runnable
    public void run() {
        boolean zM3016o;
        WorkDatabase workDatabaseM3058s = this.f5850a.m3058s();
        C0764d c0764dM3056q = this.f5850a.m3056q();
        InterfaceC1690q interfaceC1690qMo17861M = workDatabaseM3058s.mo17861M();
        workDatabaseM3058s.m37303e();
        try {
            boolean zM3010h = c0764dM3056q.m3010h(this.f5851b);
            if (this.f5852c) {
                zM3016o = this.f5850a.m3056q().m3015n(this.f5851b);
            } else {
                if (!zM3010h && interfaceC1690qMo17861M.mo6525l(this.f5851b) == EnumC3963w.RUNNING) {
                    interfaceC1690qMo17861M.mo6515b(EnumC3963w.ENQUEUED, this.f5851b);
                }
                zM3016o = this.f5850a.m3056q().m3016o(this.f5851b);
            }
            AbstractC3953m.m17984c().mo17987a(f5849d, String.format("StopWorkRunnable for %s; Processor.stopWork = %s", this.f5851b, Boolean.valueOf(zM3016o)), new Throwable[0]);
            workDatabaseM3058s.m37300B();
        } finally {
            workDatabaseM3058s.m37305i();
        }
    }
}
