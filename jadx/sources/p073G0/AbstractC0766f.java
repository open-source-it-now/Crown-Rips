package p073G0;

import android.content.Context;
import androidx.work.AbstractC3953m;
import androidx.work.C3923b;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemjob.SystemJobService;
import java.util.Iterator;
import java.util.List;
import p097I0.C0913c;
import p157N0.C1689p;
import p157N0.InterfaceC1690q;
import p169O0.AbstractC1769g;

/* JADX INFO: renamed from: G0.f */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC0766f {

    /* JADX INFO: renamed from: a */
    private static final String f2468a = AbstractC3953m.m17986f("Schedulers");

    /* JADX INFO: renamed from: a */
    static InterfaceC0765e m3020a(Context context, C0769i c0769i) {
        C0913c c0913c = new C0913c(context, c0769i);
        AbstractC1769g.m6998a(context, SystemJobService.class, true);
        AbstractC3953m.m17984c().mo17987a(f2468a, "Created SystemJobScheduler and enabled SystemJobService", new Throwable[0]);
        return c0913c;
    }

    /* JADX INFO: renamed from: b */
    public static void m3021b(C3923b c3923b, WorkDatabase workDatabase, List list) {
        if (list == null || list.size() == 0) {
            return;
        }
        InterfaceC1690q interfaceC1690qMo17861M = workDatabase.mo17861M();
        workDatabase.m37303e();
        try {
            List listMo6519f = interfaceC1690qMo17861M.mo6519f(c3923b.m17802h());
            List listMo6531r = interfaceC1690qMo17861M.mo6531r(200);
            if (listMo6519f != null && listMo6519f.size() > 0) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                Iterator it = listMo6519f.iterator();
                while (it.hasNext()) {
                    interfaceC1690qMo17861M.mo6516c(((C1689p) it.next()).f5519a, jCurrentTimeMillis);
                }
            }
            workDatabase.m37300B();
            workDatabase.m37305i();
            if (listMo6519f != null && listMo6519f.size() > 0) {
                C1689p[] c1689pArr = (C1689p[]) listMo6519f.toArray(new C1689p[listMo6519f.size()]);
                Iterator it2 = list.iterator();
                while (it2.hasNext()) {
                    InterfaceC0765e interfaceC0765e = (InterfaceC0765e) it2.next();
                    if (interfaceC0765e.mo3018c()) {
                        interfaceC0765e.mo3017a(c1689pArr);
                    }
                }
            }
            if (listMo6531r == null || listMo6531r.size() <= 0) {
                return;
            }
            C1689p[] c1689pArr2 = (C1689p[]) listMo6531r.toArray(new C1689p[listMo6531r.size()]);
            Iterator it3 = list.iterator();
            while (it3.hasNext()) {
                InterfaceC0765e interfaceC0765e2 = (InterfaceC0765e) it3.next();
                if (!interfaceC0765e2.mo3018c()) {
                    interfaceC0765e2.mo3017a(c1689pArr2);
                }
            }
        } catch (Throwable th) {
            workDatabase.m37305i();
            throw th;
        }
    }
}
