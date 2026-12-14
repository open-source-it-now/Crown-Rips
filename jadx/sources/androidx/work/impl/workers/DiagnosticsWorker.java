package androidx.work.impl.workers;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.AbstractC3953m;
import androidx.work.ListenableWorker;
import androidx.work.Worker;
import androidx.work.WorkerParameters;
import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import p073G0.C0769i;
import p157N0.C1680g;
import p157N0.C1689p;
import p157N0.InterfaceC1681h;
import p157N0.InterfaceC1684k;
import p157N0.InterfaceC1690q;
import p157N0.InterfaceC1693t;

/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class DiagnosticsWorker extends Worker {

    /* JADX INFO: renamed from: a */
    private static final String f16232a = AbstractC3953m.m17986f("DiagnosticsWrkr");

    public DiagnosticsWorker(Context context, WorkerParameters workerParameters) {
        super(context, workerParameters);
    }

    /* JADX INFO: renamed from: a */
    private static String m17978a(C1689p c1689p, String str, Integer num, String str2) {
        return String.format("\n%s\t %s\t %s\t %s\t %s\t %s\t", c1689p.f5519a, c1689p.f5521c, num, c1689p.f5520b.name(), str, str2);
    }

    /* JADX INFO: renamed from: c */
    private static String m17979c(InterfaceC1684k interfaceC1684k, InterfaceC1693t interfaceC1693t, InterfaceC1681h interfaceC1681h, List list) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append(String.format("\n Id \t Class Name\t %s\t State\t Unique Name\t Tags\t", "Job Id"));
        Iterator it = list.iterator();
        while (it.hasNext()) {
            C1689p c1689p = (C1689p) it.next();
            C1680g c1680gMo6497b = interfaceC1681h.mo6497b(c1689p.f5519a);
            sb2.append(m17978a(c1689p, TextUtils.join(",", interfaceC1684k.mo6502b(c1689p.f5519a)), c1680gMo6497b != null ? Integer.valueOf(c1680gMo6497b.f5497b) : null, TextUtils.join(",", interfaceC1693t.mo6535a(c1689p.f5519a))));
        }
        return sb2.toString();
    }

    @Override // androidx.work.Worker
    public ListenableWorker.AbstractC3919a doWork() {
        WorkDatabase workDatabaseM3058s = C0769i.m3042o(getApplicationContext()).m3058s();
        InterfaceC1690q interfaceC1690qMo17861M = workDatabaseM3058s.mo17861M();
        InterfaceC1684k interfaceC1684kMo17859K = workDatabaseM3058s.mo17859K();
        InterfaceC1693t interfaceC1693tMo17862N = workDatabaseM3058s.mo17862N();
        InterfaceC1681h interfaceC1681hMo17858J = workDatabaseM3058s.mo17858J();
        List listMo6518e = interfaceC1690qMo17861M.mo6518e(System.currentTimeMillis() - TimeUnit.DAYS.toMillis(1L));
        List listMo6522i = interfaceC1690qMo17861M.mo6522i();
        List listMo6531r = interfaceC1690qMo17861M.mo6531r(200);
        if (listMo6518e != null && !listMo6518e.isEmpty()) {
            AbstractC3953m abstractC3953mM17984c = AbstractC3953m.m17984c();
            String str = f16232a;
            abstractC3953mM17984c.mo17989d(str, "Recently completed work:\n\n", new Throwable[0]);
            AbstractC3953m.m17984c().mo17989d(str, m17979c(interfaceC1684kMo17859K, interfaceC1693tMo17862N, interfaceC1681hMo17858J, listMo6518e), new Throwable[0]);
        }
        if (listMo6522i != null && !listMo6522i.isEmpty()) {
            AbstractC3953m abstractC3953mM17984c2 = AbstractC3953m.m17984c();
            String str2 = f16232a;
            abstractC3953mM17984c2.mo17989d(str2, "Running work:\n\n", new Throwable[0]);
            AbstractC3953m.m17984c().mo17989d(str2, m17979c(interfaceC1684kMo17859K, interfaceC1693tMo17862N, interfaceC1681hMo17858J, listMo6522i), new Throwable[0]);
        }
        if (listMo6531r != null && !listMo6531r.isEmpty()) {
            AbstractC3953m abstractC3953mM17984c3 = AbstractC3953m.m17984c();
            String str3 = f16232a;
            abstractC3953mM17984c3.mo17989d(str3, "Enqueued work:\n\n", new Throwable[0]);
            AbstractC3953m.m17984c().mo17989d(str3, m17979c(interfaceC1684kMo17859K, interfaceC1693tMo17862N, interfaceC1681hMo17858J, listMo6531r), new Throwable[0]);
        }
        return ListenableWorker.AbstractC3919a.m17778c();
    }
}
