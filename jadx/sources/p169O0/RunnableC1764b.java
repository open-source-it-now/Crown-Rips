package p169O0;

import android.text.TextUtils;
import androidx.work.AbstractC3953m;
import androidx.work.AbstractC3965y;
import androidx.work.EnumC3928g;
import androidx.work.EnumC3963w;
import androidx.work.InterfaceC3956p;
import androidx.work.impl.WorkDatabase;
import androidx.work.impl.background.systemalarm.RescheduleReceiver;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p073G0.AbstractC0766f;
import p073G0.C0763c;
import p073G0.C0767g;
import p073G0.C0769i;
import p157N0.C1674a;
import p157N0.C1683j;
import p157N0.C1689p;
import p157N0.C1692s;
import p157N0.InterfaceC1675b;
import p157N0.InterfaceC1690q;

/* JADX INFO: renamed from: O0.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class RunnableC1764b implements Runnable {

    /* JADX INFO: renamed from: c */
    private static final String f5833c = AbstractC3953m.m17986f("EnqueueRunnable");

    /* JADX INFO: renamed from: a */
    private final C0767g f5834a;

    /* JADX INFO: renamed from: b */
    private final C0763c f5835b = new C0763c();

    public RunnableC1764b(C0767g c0767g) {
        this.f5834a = c0767g;
    }

    /* JADX INFO: renamed from: b */
    private static boolean m6984b(C0767g c0767g) {
        boolean zM6985c = m6985c(c0767g.m3030g(), c0767g.m3029f(), (String[]) C0767g.m3023l(c0767g).toArray(new String[0]), c0767g.m3027d(), c0767g.m3025b());
        c0767g.m3033k();
        return zM6985c;
    }

    /* JADX WARN: Code duplicated, block: B:82:0x0135 A[PHI: r0 r8 r11 r12 r13
  0x0135: PHI (r0v1 java.lang.String[]) = 
  (r0v0 java.lang.String[])
  (r0v0 java.lang.String[])
  (r0v0 java.lang.String[])
  (r0v13 java.lang.String[])
  (r0v13 java.lang.String[])
 binds: [B:28:0x0061, B:29:0x0063, B:31:0x0071, B:81:0x0134, B:80:0x0132] A[DONT_GENERATE, DONT_INLINE]
  0x0135: PHI (r8v2 boolean) = (r8v1 boolean), (r8v1 boolean), (r8v1 boolean), (r8v5 boolean), (r8v6 boolean) binds: [B:28:0x0061, B:29:0x0063, B:31:0x0071, B:81:0x0134, B:80:0x0132] A[DONT_GENERATE, DONT_INLINE]
  0x0135: PHI (r11v2 boolean) = (r11v1 boolean), (r11v1 boolean), (r11v1 boolean), (r11v4 boolean), (r11v4 boolean) binds: [B:28:0x0061, B:29:0x0063, B:31:0x0071, B:81:0x0134, B:80:0x0132] A[DONT_GENERATE, DONT_INLINE]
  0x0135: PHI (r12v2 boolean) = (r12v1 boolean), (r12v1 boolean), (r12v1 boolean), (r12v5 boolean), (r12v5 boolean) binds: [B:28:0x0061, B:29:0x0063, B:31:0x0071, B:81:0x0134, B:80:0x0132] A[DONT_GENERATE, DONT_INLINE]
  0x0135: PHI (r13v2 boolean) = (r13v1 boolean), (r13v1 boolean), (r13v1 boolean), (r13v5 boolean), (r13v5 boolean) binds: [B:28:0x0061, B:29:0x0063, B:31:0x0071, B:81:0x0134, B:80:0x0132] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX INFO: renamed from: c */
    private static boolean m6985c(C0769i c0769i, List list, String[] strArr, String str, EnumC3928g enumC3928g) {
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        String[] strArr2 = strArr;
        long jCurrentTimeMillis = System.currentTimeMillis();
        WorkDatabase workDatabaseM3058s = c0769i.m3058s();
        boolean z14 = strArr2 != null && strArr2.length > 0;
        if (z14) {
            z10 = false;
            z11 = false;
            z12 = true;
            for (String str2 : strArr2) {
                C1689p c1689pMo6526m = workDatabaseM3058s.mo17861M().mo6526m(str2);
                if (c1689pMo6526m == null) {
                    AbstractC3953m.m17984c().mo17988b(f5833c, String.format("Prerequisite %s doesn't exist; not enqueuing", str2), new Throwable[0]);
                    return false;
                }
                EnumC3963w enumC3963w = c1689pMo6526m.f5520b;
                z12 &= enumC3963w == EnumC3963w.SUCCEEDED;
                if (enumC3963w == EnumC3963w.FAILED) {
                    z11 = true;
                } else if (enumC3963w == EnumC3963w.CANCELLED) {
                    z10 = true;
                }
            }
        } else {
            z10 = false;
            z11 = false;
            z12 = true;
        }
        boolean zIsEmpty = TextUtils.isEmpty(str);
        if (zIsEmpty || z14) {
            z13 = false;
        } else {
            List<C1689p.b> listMo6517d = workDatabaseM3058s.mo17861M().mo6517d(str);
            if (listMo6517d.isEmpty()) {
                z13 = false;
            } else if (enumC3928g == EnumC3928g.APPEND || enumC3928g == EnumC3928g.APPEND_OR_REPLACE) {
                InterfaceC1675b interfaceC1675bMo17856E = workDatabaseM3058s.mo17856E();
                List arrayList = new ArrayList();
                for (C1689p.b bVar : listMo6517d) {
                    if (!interfaceC1675bMo17856E.mo6489d(bVar.f5537a)) {
                        EnumC3963w enumC3963w2 = bVar.f5538b;
                        boolean z15 = (enumC3963w2 == EnumC3963w.SUCCEEDED) & z12;
                        if (enumC3963w2 == EnumC3963w.FAILED) {
                            z11 = true;
                        } else if (enumC3963w2 == EnumC3963w.CANCELLED) {
                            z10 = true;
                        }
                        arrayList.add(bVar.f5537a);
                        z12 = z15;
                    }
                }
                if (enumC3928g == EnumC3928g.APPEND_OR_REPLACE && (z10 || z11)) {
                    InterfaceC1690q interfaceC1690qMo17861M = workDatabaseM3058s.mo17861M();
                    Iterator it = interfaceC1690qMo17861M.mo6517d(str).iterator();
                    while (it.hasNext()) {
                        interfaceC1690qMo17861M.mo6514a(((C1689p.b) it.next()).f5537a);
                    }
                    arrayList = Collections.EMPTY_LIST;
                    z10 = false;
                    z11 = false;
                }
                strArr2 = (String[]) arrayList.toArray(strArr2);
                z14 = strArr2.length > 0;
                z13 = false;
            } else {
                if (enumC3928g == EnumC3928g.KEEP) {
                    Iterator it2 = listMo6517d.iterator();
                    while (it2.hasNext()) {
                        EnumC3963w enumC3963w3 = ((C1689p.b) it2.next()).f5538b;
                        if (enumC3963w3 == EnumC3963w.ENQUEUED || enumC3963w3 == EnumC3963w.RUNNING) {
                            return false;
                        }
                    }
                }
                AbstractRunnableC1763a.m6978c(str, c0769i, false).run();
                InterfaceC1690q interfaceC1690qMo17861M2 = workDatabaseM3058s.mo17861M();
                Iterator it3 = listMo6517d.iterator();
                while (it3.hasNext()) {
                    interfaceC1690qMo17861M2.mo6514a(((C1689p.b) it3.next()).f5537a);
                }
                z13 = true;
            }
        }
        Iterator it4 = list.iterator();
        while (it4.hasNext()) {
            AbstractC3965y abstractC3965y = (AbstractC3965y) it4.next();
            C1689p c1689pM18007c = abstractC3965y.m18007c();
            if (!z14 || z12) {
                if (c1689pM18007c.m6511d()) {
                    c1689pM18007c.f5532n = 0L;
                } else {
                    c1689pM18007c.f5532n = jCurrentTimeMillis;
                }
            } else if (z11) {
                c1689pM18007c.f5520b = EnumC3963w.FAILED;
            } else if (z10) {
                c1689pM18007c.f5520b = EnumC3963w.CANCELLED;
            } else {
                c1689pM18007c.f5520b = EnumC3963w.BLOCKED;
            }
            if (c1689pM18007c.f5520b == EnumC3963w.ENQUEUED) {
                z13 = true;
            }
            workDatabaseM3058s.mo17861M().mo6533t(c1689pM18007c);
            if (z14) {
                int length = strArr2.length;
                int i10 = 0;
                while (i10 < length) {
                    workDatabaseM3058s.mo17856E().mo6487b(new C1674a(abstractC3965y.m18005a(), strArr2[i10]));
                    i10++;
                    strArr2 = strArr2;
                    it4 = it4;
                }
            }
            String[] strArr3 = strArr2;
            Iterator it5 = it4;
            Iterator it6 = abstractC3965y.m18006b().iterator();
            while (it6.hasNext()) {
                workDatabaseM3058s.mo17862N().mo6536b(new C1692s((String) it6.next(), abstractC3965y.m18005a()));
            }
            if (!zIsEmpty) {
                workDatabaseM3058s.mo17859K().mo6501a(new C1683j(str, abstractC3965y.m18005a()));
            }
            strArr2 = strArr3;
            it4 = it5;
        }
        return z13;
    }

    /* JADX INFO: renamed from: e */
    private static boolean m6986e(C0767g c0767g) {
        List<C0767g> listM3028e = c0767g.m3028e();
        boolean z10 = false;
        if (listM3028e != null) {
            boolean zM6986e = false;
            for (C0767g c0767g2 : listM3028e) {
                if (c0767g2.m3032j()) {
                    AbstractC3953m.m17984c().mo17991h(f5833c, String.format("Already enqueued work ids (%s).", TextUtils.join(", ", c0767g2.m3026c())), new Throwable[0]);
                } else {
                    zM6986e |= m6986e(c0767g2);
                }
            }
            z10 = zM6986e;
        }
        return m6984b(c0767g) | z10;
    }

    /* JADX INFO: renamed from: a */
    public boolean m6987a() {
        WorkDatabase workDatabaseM3058s = this.f5834a.m3030g().m3058s();
        workDatabaseM3058s.m37303e();
        try {
            boolean zM6986e = m6986e(this.f5834a);
            workDatabaseM3058s.m37300B();
            return zM6986e;
        } finally {
            workDatabaseM3058s.m37305i();
        }
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC3956p m6988d() {
        return this.f5835b;
    }

    /* JADX INFO: renamed from: f */
    public void m6989f() {
        C0769i c0769iM3030g = this.f5834a.m3030g();
        AbstractC0766f.m3021b(c0769iM3030g.m3054m(), c0769iM3030g.m3058s(), c0769iM3030g.m3057r());
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            if (this.f5834a.m3031h()) {
                throw new IllegalStateException(String.format("WorkContinuation has cycles (%s)", this.f5834a));
            }
            if (m6987a()) {
                AbstractC1769g.m6998a(this.f5834a.m3030g().m3053l(), RescheduleReceiver.class, true);
                m6989f();
            }
            this.f5835b.m3002a(InterfaceC3956p.f16244a);
        } catch (Throwable th) {
            this.f5835b.m3002a(new InterfaceC3956p.b.a(th));
        }
    }
}
