package p085H0;

import androidx.work.AbstractC3953m;
import androidx.work.InterfaceC3961u;
import java.util.HashMap;
import java.util.Map;
import p157N0.C1689p;

/* JADX INFO: renamed from: H0.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0849a {

    /* JADX INFO: renamed from: d */
    static final String f2729d = AbstractC3953m.m17986f("DelayedWorkTracker");

    /* JADX INFO: renamed from: a */
    final C0850b f2730a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC3961u f2731b;

    /* JADX INFO: renamed from: c */
    private final Map f2732c = new HashMap();

    /* JADX INFO: renamed from: H0.a$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements Runnable {

        /* JADX INFO: renamed from: a */
        final /* synthetic */ C1689p f2733a;

        a(C1689p c1689p) {
            this.f2733a = c1689p;
        }

        @Override // java.lang.Runnable
        public void run() {
            AbstractC3953m.m17984c().mo17987a(C0849a.f2729d, String.format("Scheduling work %s", this.f2733a.f5519a), new Throwable[0]);
            C0849a.this.f2730a.mo3017a(this.f2733a);
        }
    }

    public C0849a(C0850b c0850b, InterfaceC3961u interfaceC3961u) {
        this.f2730a = c0850b;
        this.f2731b = interfaceC3961u;
    }

    /* JADX INFO: renamed from: a */
    public void m3292a(C1689p c1689p) {
        Runnable runnable = (Runnable) this.f2732c.remove(c1689p.f5519a);
        if (runnable != null) {
            this.f2731b.mo3000b(runnable);
        }
        a aVar = new a(c1689p);
        this.f2732c.put(c1689p.f5519a, aVar);
        this.f2731b.mo2999a(c1689p.m6508a() - System.currentTimeMillis(), aVar);
    }

    /* JADX INFO: renamed from: b */
    public void m3293b(String str) {
        Runnable runnable = (Runnable) this.f2732c.remove(str);
        if (runnable != null) {
            this.f2731b.mo3000b(runnable);
        }
    }
}
