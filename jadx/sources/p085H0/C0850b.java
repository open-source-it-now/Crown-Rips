package p085H0;

import android.content.Context;
import android.text.TextUtils;
import androidx.work.AbstractC3953m;
import androidx.work.C3923b;
import androidx.work.EnumC3963w;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import p073G0.C0769i;
import p073G0.InterfaceC0762b;
import p073G0.InterfaceC0765e;
import p109J0.C1025d;
import p109J0.InterfaceC1024c;
import p157N0.C1689p;
import p169O0.AbstractC1771i;
import p181P0.InterfaceC1894a;

/* JADX INFO: renamed from: H0.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0850b implements InterfaceC0765e, InterfaceC1024c, InterfaceC0762b {

    /* JADX INFO: renamed from: o */
    private static final String f2735o = AbstractC3953m.m17986f("GreedyScheduler");

    /* JADX INFO: renamed from: a */
    private final Context f2736a;

    /* JADX INFO: renamed from: b */
    private final C0769i f2737b;

    /* JADX INFO: renamed from: c */
    private final C1025d f2738c;

    /* JADX INFO: renamed from: e */
    private C0849a f2740e;

    /* JADX INFO: renamed from: f */
    private boolean f2741f;

    /* JADX INFO: renamed from: n */
    Boolean f2743n;

    /* JADX INFO: renamed from: d */
    private final Set f2739d = new HashSet();

    /* JADX INFO: renamed from: i */
    private final Object f2742i = new Object();

    public C0850b(Context context, C3923b c3923b, InterfaceC1894a interfaceC1894a, C0769i c0769i) {
        this.f2736a = context;
        this.f2737b = c0769i;
        this.f2738c = new C1025d(context, interfaceC1894a, this);
        this.f2740e = new C0849a(this, c3923b.m17805k());
    }

    /* JADX INFO: renamed from: g */
    private void m3294g() {
        this.f2743n = Boolean.valueOf(AbstractC1771i.m7003b(this.f2736a, this.f2737b.m3054m()));
    }

    /* JADX INFO: renamed from: h */
    private void m3295h() {
        if (this.f2741f) {
            return;
        }
        this.f2737b.m3056q().m3007c(this);
        this.f2741f = true;
    }

    /* JADX INFO: renamed from: i */
    private void m3296i(String str) {
        synchronized (this.f2742i) {
            try {
                for (C1689p c1689p : this.f2739d) {
                    if (c1689p.f5519a.equals(str)) {
                        AbstractC3953m.m17984c().mo17987a(f2735o, String.format("Stopping tracking for %s", str), new Throwable[0]);
                        this.f2739d.remove(c1689p);
                        this.f2738c.m3937d(this.f2739d);
                        break;
                    }
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p073G0.InterfaceC0765e
    /* JADX INFO: renamed from: a */
    public void mo3017a(C1689p... c1689pArr) {
        if (this.f2743n == null) {
            m3294g();
        }
        if (!this.f2743n.booleanValue()) {
            AbstractC3953m.m17984c().mo17989d(f2735o, "Ignoring schedule request in a secondary process", new Throwable[0]);
            return;
        }
        m3295h();
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        for (C1689p c1689p : c1689pArr) {
            long jM6508a = c1689p.m6508a();
            long jCurrentTimeMillis = System.currentTimeMillis();
            if (c1689p.f5520b == EnumC3963w.ENQUEUED) {
                if (jCurrentTimeMillis < jM6508a) {
                    C0849a c0849a = this.f2740e;
                    if (c0849a != null) {
                        c0849a.m3292a(c1689p);
                    }
                } else if (!c1689p.m6509b()) {
                    AbstractC3953m.m17984c().mo17987a(f2735o, String.format("Starting work for %s", c1689p.f5519a), new Throwable[0]);
                    this.f2737b.m3063y(c1689p.f5519a);
                } else if (c1689p.f5528j.m17816h()) {
                    AbstractC3953m.m17984c().mo17987a(f2735o, String.format("Ignoring WorkSpec %s, Requires device idle.", c1689p), new Throwable[0]);
                } else if (c1689p.f5528j.m17813e()) {
                    AbstractC3953m.m17984c().mo17987a(f2735o, String.format("Ignoring WorkSpec %s, Requires ContentUri triggers.", c1689p), new Throwable[0]);
                } else {
                    hashSet.add(c1689p);
                    hashSet2.add(c1689p.f5519a);
                }
            }
        }
        synchronized (this.f2742i) {
            try {
                if (!hashSet.isEmpty()) {
                    AbstractC3953m.m17984c().mo17987a(f2735o, String.format("Starting tracking for [%s]", TextUtils.join(",", hashSet2)), new Throwable[0]);
                    this.f2739d.addAll(hashSet);
                    this.f2738c.m3937d(this.f2739d);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p109J0.InterfaceC1024c
    /* JADX INFO: renamed from: b */
    public void mo3297b(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            AbstractC3953m.m17984c().mo17987a(f2735o, String.format("Constraints not met: Cancelling work ID %s", str), new Throwable[0]);
            this.f2737b.m3045B(str);
        }
    }

    @Override // p073G0.InterfaceC0765e
    /* JADX INFO: renamed from: c */
    public boolean mo3018c() {
        return false;
    }

    @Override // p073G0.InterfaceC0762b
    /* JADX INFO: renamed from: d */
    public void mo3001d(String str, boolean z10) {
        m3296i(str);
    }

    @Override // p073G0.InterfaceC0765e
    /* JADX INFO: renamed from: e */
    public void mo3019e(String str) {
        if (this.f2743n == null) {
            m3294g();
        }
        if (!this.f2743n.booleanValue()) {
            AbstractC3953m.m17984c().mo17989d(f2735o, "Ignoring schedule request in non-main process", new Throwable[0]);
            return;
        }
        m3295h();
        AbstractC3953m.m17984c().mo17987a(f2735o, String.format("Cancelling work ID %s", str), new Throwable[0]);
        C0849a c0849a = this.f2740e;
        if (c0849a != null) {
            c0849a.m3293b(str);
        }
        this.f2737b.m3045B(str);
    }

    @Override // p109J0.InterfaceC1024c
    /* JADX INFO: renamed from: f */
    public void mo3298f(List list) {
        Iterator it = list.iterator();
        while (it.hasNext()) {
            String str = (String) it.next();
            AbstractC3953m.m17984c().mo17987a(f2735o, String.format("Constraints met: Scheduling work ID %s", str), new Throwable[0]);
            this.f2737b.m3063y(str);
        }
    }
}
