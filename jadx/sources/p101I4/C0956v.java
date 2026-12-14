package p101I4;

import java.util.Iterator;
import java.util.concurrent.Executor;
import p017B4.AbstractC0165o;
import p113J4.InterfaceC1062d;
import p125K4.InterfaceC1222b;

/* JADX INFO: renamed from: I4.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C0956v {

    /* JADX INFO: renamed from: a */
    private final Executor f3010a;

    /* JADX INFO: renamed from: b */
    private final InterfaceC1062d f3011b;

    /* JADX INFO: renamed from: c */
    private final InterfaceC0958x f3012c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC1222b f3013d;

    C0956v(Executor executor, InterfaceC1062d interfaceC1062d, InterfaceC0958x interfaceC0958x, InterfaceC1222b interfaceC1222b) {
        this.f3010a = executor;
        this.f3011b = interfaceC1062d;
        this.f3012c = interfaceC0958x;
        this.f3013d = interfaceC1222b;
    }

    /* JADX INFO: renamed from: a */
    public static /* synthetic */ Object m3578a(C0956v c0956v) {
        Iterator it = c0956v.f3011b.mo4064g0().iterator();
        while (it.hasNext()) {
            c0956v.f3012c.mo3547a((AbstractC0165o) it.next(), 1);
        }
        return null;
    }

    /* JADX INFO: renamed from: c */
    public void m3580c() {
        this.f3010a.execute(new Runnable() { // from class: I4.t
            @Override // java.lang.Runnable
            public final void run() {
                C0956v c0956v = this.f3008a;
                c0956v.f3013d.mo4061c(new InterfaceC1222b.a() { // from class: I4.u
                    @Override // p125K4.InterfaceC1222b.a
                    public final Object execute() {
                        return C0956v.m3578a(c0956v);
                    }
                });
            }
        });
    }
}
