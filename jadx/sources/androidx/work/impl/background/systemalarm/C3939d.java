package androidx.work.impl.background.systemalarm;

import android.content.Context;
import android.content.Intent;
import android.os.PowerManager;
import androidx.work.AbstractC3953m;
import java.util.Collections;
import java.util.List;
import p073G0.InterfaceC0762b;
import p109J0.C1025d;
import p109J0.InterfaceC1024c;
import p157N0.C1689p;
import p169O0.AbstractC1775m;
import p169O0.C1779q;

/* JADX INFO: renamed from: androidx.work.impl.background.systemalarm.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3939d implements InterfaceC1024c, InterfaceC0762b, C1779q.b {

    /* JADX INFO: renamed from: p */
    private static final String f16129p = AbstractC3953m.m17986f("DelayMetCommandHandler");

    /* JADX INFO: renamed from: a */
    private final Context f16130a;

    /* JADX INFO: renamed from: b */
    private final int f16131b;

    /* JADX INFO: renamed from: c */
    private final String f16132c;

    /* JADX INFO: renamed from: d */
    private final C3940e f16133d;

    /* JADX INFO: renamed from: e */
    private final C1025d f16134e;

    /* JADX INFO: renamed from: n */
    private PowerManager.WakeLock f16137n;

    /* JADX INFO: renamed from: o */
    private boolean f16138o = false;

    /* JADX INFO: renamed from: i */
    private int f16136i = 0;

    /* JADX INFO: renamed from: f */
    private final Object f16135f = new Object();

    C3939d(Context context, int i10, String str, C3940e c3940e) {
        this.f16130a = context;
        this.f16131b = i10;
        this.f16133d = c3940e;
        this.f16132c = str;
        this.f16134e = new C1025d(context, c3940e.m17918f(), this);
    }

    /* JADX INFO: renamed from: c */
    private void m17909c() {
        synchronized (this.f16135f) {
            try {
                this.f16134e.m3938e();
                this.f16133d.m17920h().m7013c(this.f16132c);
                PowerManager.WakeLock wakeLock = this.f16137n;
                if (wakeLock != null && wakeLock.isHeld()) {
                    AbstractC3953m.m17984c().mo17987a(f16129p, String.format("Releasing wakelock %s for WorkSpec %s", this.f16137n, this.f16132c), new Throwable[0]);
                    this.f16137n.release();
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX INFO: renamed from: g */
    private void m17910g() {
        synchronized (this.f16135f) {
            try {
                if (this.f16136i < 2) {
                    this.f16136i = 2;
                    AbstractC3953m abstractC3953mM17984c = AbstractC3953m.m17984c();
                    String str = f16129p;
                    abstractC3953mM17984c.mo17987a(str, String.format("Stopping work for WorkSpec %s", this.f16132c), new Throwable[0]);
                    Intent intentM17898f = C3937b.m17898f(this.f16130a, this.f16132c);
                    C3940e c3940e = this.f16133d;
                    c3940e.m17922k(new C3940e.b(c3940e, intentM17898f, this.f16131b));
                    if (this.f16133d.m17917e().m3009g(this.f16132c)) {
                        AbstractC3953m.m17984c().mo17987a(str, String.format("WorkSpec %s needs to be rescheduled", this.f16132c), new Throwable[0]);
                        Intent intentM17897e = C3937b.m17897e(this.f16130a, this.f16132c);
                        C3940e c3940e2 = this.f16133d;
                        c3940e2.m17922k(new C3940e.b(c3940e2, intentM17897e, this.f16131b));
                    } else {
                        AbstractC3953m.m17984c().mo17987a(str, String.format("Processor does not have WorkSpec %s. No need to reschedule ", this.f16132c), new Throwable[0]);
                    }
                } else {
                    AbstractC3953m.m17984c().mo17987a(f16129p, String.format("Already stopped work for %s", this.f16132c), new Throwable[0]);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    @Override // p169O0.C1779q.b
    /* JADX INFO: renamed from: a */
    public void mo7014a(String str) {
        AbstractC3953m.m17984c().mo17987a(f16129p, String.format("Exceeded time limits on execution for %s", str), new Throwable[0]);
        m17910g();
    }

    @Override // p109J0.InterfaceC1024c
    /* JADX INFO: renamed from: b */
    public void mo3297b(List list) {
        m17910g();
    }

    @Override // p073G0.InterfaceC0762b
    /* JADX INFO: renamed from: d */
    public void mo3001d(String str, boolean z10) {
        AbstractC3953m.m17984c().mo17987a(f16129p, String.format("onExecuted %s, %s", str, Boolean.valueOf(z10)), new Throwable[0]);
        m17909c();
        if (z10) {
            Intent intentM17897e = C3937b.m17897e(this.f16130a, this.f16132c);
            C3940e c3940e = this.f16133d;
            c3940e.m17922k(new C3940e.b(c3940e, intentM17897e, this.f16131b));
        }
        if (this.f16138o) {
            Intent intentM17894a = C3937b.m17894a(this.f16130a);
            C3940e c3940e2 = this.f16133d;
            c3940e2.m17922k(new C3940e.b(c3940e2, intentM17894a, this.f16131b));
        }
    }

    /* JADX INFO: renamed from: e */
    void m17911e() {
        this.f16137n = AbstractC1775m.m7007b(this.f16130a, String.format("%s (%s)", this.f16132c, Integer.valueOf(this.f16131b)));
        AbstractC3953m abstractC3953mM17984c = AbstractC3953m.m17984c();
        String str = f16129p;
        abstractC3953mM17984c.mo17987a(str, String.format("Acquiring wakelock %s for WorkSpec %s", this.f16137n, this.f16132c), new Throwable[0]);
        this.f16137n.acquire();
        C1689p c1689pMo6526m = this.f16133d.m17919g().m3058s().mo17861M().mo6526m(this.f16132c);
        if (c1689pMo6526m == null) {
            m17910g();
            return;
        }
        boolean zM6509b = c1689pMo6526m.m6509b();
        this.f16138o = zM6509b;
        if (zM6509b) {
            this.f16134e.m3937d(Collections.singletonList(c1689pMo6526m));
        } else {
            AbstractC3953m.m17984c().mo17987a(str, String.format("No constraints for %s", this.f16132c), new Throwable[0]);
            mo3298f(Collections.singletonList(this.f16132c));
        }
    }

    @Override // p109J0.InterfaceC1024c
    /* JADX INFO: renamed from: f */
    public void mo3298f(List list) {
        if (list.contains(this.f16132c)) {
            synchronized (this.f16135f) {
                try {
                    if (this.f16136i == 0) {
                        this.f16136i = 1;
                        AbstractC3953m.m17984c().mo17987a(f16129p, String.format("onAllConstraintsMet for %s", this.f16132c), new Throwable[0]);
                        if (this.f16133d.m17917e().m3012j(this.f16132c)) {
                            this.f16133d.m17920h().m7012b(this.f16132c, 600000L, this);
                        } else {
                            m17909c();
                        }
                    } else {
                        AbstractC3953m.m17984c().mo17987a(f16129p, String.format("Already started work for %s", this.f16132c), new Throwable[0]);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }
}
