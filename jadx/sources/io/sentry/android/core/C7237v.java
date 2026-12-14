package io.sentry.android.core;

import io.sentry.AbstractC7431g2;
import io.sentry.AbstractC7523o2;
import io.sentry.C7015U0;
import io.sentry.C7409d4;
import io.sentry.C7524o3;
import io.sentry.C7584r1;
import io.sentry.C7725w3;
import io.sentry.EnumC7422f3;
import io.sentry.EnumC7482k;
import io.sentry.EnumC7632t1;
import io.sentry.ILogger;
import io.sentry.InterfaceC6975M;
import io.sentry.InterfaceC6980N;
import io.sentry.InterfaceC7046a0;
import io.sentry.InterfaceC7405d0;
import io.sentry.InterfaceC7411e0;
import io.sentry.InterfaceC7458i;
import io.sentry.android.core.internal.util.C7175E;
import io.sentry.protocol.C7574x;
import io.sentry.transport.C7662z;
import io.sentry.util.AbstractC7669B;
import io.sentry.util.C7678a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;

/* JADX INFO: renamed from: io.sentry.android.core.v */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C7237v implements InterfaceC6980N, C7662z.b {

    /* JADX INFO: renamed from: A */
    private int f28436A;

    /* JADX INFO: renamed from: B */
    private final C7678a f28437B;

    /* JADX INFO: renamed from: C */
    private final C7678a f28438C;

    /* JADX INFO: renamed from: a */
    private final ILogger f28439a;

    /* JADX INFO: renamed from: b */
    private final String f28440b;

    /* JADX INFO: renamed from: c */
    private final int f28441c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC7405d0 f28442d;

    /* JADX INFO: renamed from: e */
    private final C7133e0 f28443e;

    /* JADX INFO: renamed from: i */
    private final C7175E f28445i;

    /* JADX INFO: renamed from: p */
    private InterfaceC7046a0 f28448p;

    /* JADX INFO: renamed from: q */
    private Future f28449q;

    /* JADX INFO: renamed from: r */
    private InterfaceC7458i f28450r;

    /* JADX INFO: renamed from: t */
    private C7574x f28452t;

    /* JADX INFO: renamed from: u */
    private C7574x f28453u;

    /* JADX INFO: renamed from: v */
    private final AtomicBoolean f28454v;

    /* JADX INFO: renamed from: w */
    private AbstractC7523o2 f28455w;

    /* JADX INFO: renamed from: x */
    private volatile boolean f28456x;

    /* JADX INFO: renamed from: y */
    private boolean f28457y;

    /* JADX INFO: renamed from: z */
    private boolean f28458z;

    /* JADX INFO: renamed from: f */
    private boolean f28444f = false;

    /* JADX INFO: renamed from: n */
    private C7082M f28446n = null;

    /* JADX INFO: renamed from: o */
    private boolean f28447o = false;

    /* JADX INFO: renamed from: s */
    private final List f28451s = new ArrayList();

    /* JADX INFO: renamed from: io.sentry.android.core.v$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    static /* synthetic */ class a {

        /* JADX INFO: renamed from: a */
        static final /* synthetic */ int[] f28459a;

        static {
            int[] iArr = new int[EnumC7632t1.values().length];
            f28459a = iArr;
            try {
                iArr[EnumC7632t1.TRACE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f28459a[EnumC7632t1.MANUAL.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
        }
    }

    public C7237v(C7133e0 c7133e0, C7175E c7175e, ILogger iLogger, String str, int i10, InterfaceC7405d0 interfaceC7405d0) {
        C7574x c7574x = C7574x.f29569b;
        this.f28452t = c7574x;
        this.f28453u = c7574x;
        this.f28454v = new AtomicBoolean(false);
        this.f28455w = new C7524o3();
        this.f28456x = true;
        this.f28457y = false;
        this.f28458z = false;
        this.f28436A = 0;
        this.f28437B = new C7678a();
        this.f28438C = new C7678a();
        this.f28439a = iLogger;
        this.f28445i = c7175e;
        this.f28443e = c7133e0;
        this.f28440b = str;
        this.f28441c = i10;
        this.f28442d = interfaceC7405d0;
    }

    /* JADX INFO: renamed from: h */
    public static /* synthetic */ void m31473h(C7237v c7237v, C7725w3 c7725w3, InterfaceC7046a0 interfaceC7046a0) {
        if (c7237v.f28454v.get()) {
            return;
        }
        ArrayList arrayList = new ArrayList(c7237v.f28451s.size());
        InterfaceC7411e0 interfaceC7411e0M33360a = c7237v.f28438C.m33360a();
        try {
            Iterator it = c7237v.f28451s.iterator();
            while (it.hasNext()) {
                arrayList.add(((C7584r1.a) it.next()).m32991a(c7725w3));
            }
            c7237v.f28451s.clear();
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                interfaceC7046a0.mo30568v((C7584r1) it2.next());
            }
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    /* JADX INFO: renamed from: i */
    private void m31474i() {
        if (this.f28444f) {
            return;
        }
        this.f28444f = true;
        String str = this.f28440b;
        if (str == null) {
            this.f28439a.mo30530c(EnumC7422f3.WARNING, "Disabling profiling because no profiling traces dir path is defined in options.", new Object[0]);
            return;
        }
        int i10 = this.f28441c;
        if (i10 <= 0) {
            this.f28439a.mo30530c(EnumC7422f3.WARNING, "Disabling profiling because trace rate is set to %d", Integer.valueOf(i10));
        } else {
            this.f28446n = new C7082M(str, ((int) TimeUnit.SECONDS.toMicros(1L)) / this.f28441c, this.f28445i, null, this.f28439a);
        }
    }

    /* JADX INFO: renamed from: j */
    private void m31475j() {
        InterfaceC7046a0 interfaceC7046a0 = this.f28448p;
        if ((interfaceC7046a0 == null || interfaceC7046a0 == C7015U0.m30733A()) && AbstractC7431g2.m32213r() != C7015U0.m30733A()) {
            this.f28448p = AbstractC7431g2.m32213r();
            this.f28450r = AbstractC7431g2.m32213r().mo30559j().getCompositePerformanceCollector();
            C7662z c7662zMo30553d = this.f28448p.mo30553d();
            if (c7662zMo30553d != null) {
                c7662zMo30553d.m33325j(this);
            }
        }
    }

    /* JADX INFO: renamed from: k */
    private void m31476k(final InterfaceC7046a0 interfaceC7046a0, final C7725w3 c7725w3) {
        try {
            c7725w3.getExecutorService().submit(new Runnable() { // from class: io.sentry.android.core.u
                @Override // java.lang.Runnable
                public final void run() {
                    C7237v.m31473h(this.f28420a, c7725w3, interfaceC7046a0);
                }
            });
        } catch (Throwable th) {
            c7725w3.getLogger().mo30529b(EnumC7422f3.DEBUG, "Failed to send profile chunks.", th);
        }
    }

    /* JADX INFO: renamed from: l */
    private void m31477l() {
        m31475j();
        if (this.f28443e.m31140d() < 22) {
            return;
        }
        m31474i();
        if (this.f28446n == null) {
            return;
        }
        InterfaceC7046a0 interfaceC7046a0 = this.f28448p;
        if (interfaceC7046a0 != null) {
            C7662z c7662zMo30553d = interfaceC7046a0.mo30553d();
            if (c7662zMo30553d != null && (c7662zMo30553d.m33321A(EnumC7482k.All) || c7662zMo30553d.m33321A(EnumC7482k.ProfileChunkUi))) {
                this.f28439a.mo30530c(EnumC7422f3.WARNING, "SDK is rate limited. Stopping profiler.", new Object[0]);
                m31478m(false);
                return;
            } else {
                if (this.f28448p.mo30559j().getConnectionStatusProvider().mo30469O0() == InterfaceC6975M.a.DISCONNECTED) {
                    this.f28439a.mo30530c(EnumC7422f3.WARNING, "Device is offline. Stopping profiler.", new Object[0]);
                    m31478m(false);
                    return;
                }
                this.f28455w = this.f28448p.mo30559j().getDateProvider().now();
            }
        } else {
            this.f28455w = new C7524o3();
        }
        if (this.f28446n.m30986j() == null) {
            return;
        }
        this.f28447o = true;
        C7574x c7574x = this.f28452t;
        C7574x c7574x2 = C7574x.f29569b;
        if (c7574x.equals(c7574x2)) {
            this.f28452t = new C7574x();
        }
        if (this.f28453u.equals(c7574x2)) {
            this.f28453u = new C7574x();
        }
        InterfaceC7458i interfaceC7458i = this.f28450r;
        if (interfaceC7458i != null) {
            interfaceC7458i.mo30455c(this.f28453u.toString());
        }
        try {
            this.f28449q = this.f28442d.mo30826c(new Runnable() { // from class: io.sentry.android.core.t
                @Override // java.lang.Runnable
                public final void run() {
                    this.f28416a.m31478m(true);
                }
            }, 60000L);
        } catch (RejectedExecutionException e10) {
            this.f28439a.mo30529b(EnumC7422f3.ERROR, "Failed to schedule profiling chunk finish. Did you call Sentry.close()?", e10);
            this.f28457y = true;
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: m */
    public void m31478m(boolean z10) {
        m31475j();
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f28437B.m33360a();
        try {
            Future future = this.f28449q;
            if (future != null) {
                future.cancel(true);
            }
            if (this.f28446n != null && this.f28447o) {
                if (this.f28443e.m31140d() < 22) {
                    if (interfaceC7411e0M33360a != null) {
                        interfaceC7411e0M33360a.close();
                        return;
                    }
                    return;
                }
                InterfaceC7458i interfaceC7458i = this.f28450r;
                C7082M.b bVarM30984g = this.f28446n.m30984g(false, interfaceC7458i != null ? interfaceC7458i.mo30456d(this.f28453u.toString()) : null);
                if (bVarM30984g == null) {
                    this.f28439a.mo30530c(EnumC7422f3.ERROR, "An error occurred while collecting a profile chunk, and it won't be sent.", new Object[0]);
                } else {
                    InterfaceC7411e0 interfaceC7411e0M33360a2 = this.f28438C.m33360a();
                    try {
                        this.f28451s.add(new C7584r1.a(this.f28452t, this.f28453u, bVarM30984g.f27945d, bVarM30984g.f27944c, this.f28455w, "android"));
                        if (interfaceC7411e0M33360a2 != null) {
                            interfaceC7411e0M33360a2.close();
                        }
                    } catch (Throwable th) {
                        if (interfaceC7411e0M33360a2 == null) {
                            throw th;
                        }
                        try {
                            interfaceC7411e0M33360a2.close();
                            throw th;
                        } catch (Throwable th2) {
                            th.addSuppressed(th2);
                            throw th;
                        }
                    }
                }
                this.f28447o = false;
                C7574x c7574x = C7574x.f29569b;
                this.f28453u = c7574x;
                InterfaceC7046a0 interfaceC7046a0 = this.f28448p;
                if (interfaceC7046a0 != null) {
                    m31476k(interfaceC7046a0, interfaceC7046a0.mo30559j());
                }
                if (!z10 || this.f28457y) {
                    this.f28452t = c7574x;
                    this.f28439a.mo30530c(EnumC7422f3.DEBUG, "Profile chunk finished.", new Object[0]);
                } else {
                    this.f28439a.mo30530c(EnumC7422f3.DEBUG, "Profile chunk finished. Starting a new one.", new Object[0]);
                    m31477l();
                }
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                    return;
                }
                return;
            }
            C7574x c7574x2 = C7574x.f29569b;
            this.f28452t = c7574x2;
            this.f28453u = c7574x2;
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
        } catch (Throwable th3) {
            if (interfaceC7411e0M33360a == null) {
                throw th3;
            }
            try {
                interfaceC7411e0M33360a.close();
                throw th3;
            } catch (Throwable th4) {
                th3.addSuppressed(th4);
                throw th3;
            }
        }
    }

    @Override // io.sentry.InterfaceC6980N
    /* JADX INFO: renamed from: a */
    public void mo30533a(boolean z10) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f28437B.m33360a();
        try {
            this.f28436A = 0;
            this.f28457y = true;
            if (z10) {
                m31478m(false);
                this.f28454v.set(true);
            }
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // io.sentry.InterfaceC6980N
    /* JADX INFO: renamed from: b */
    public C7574x mo30534b() {
        return this.f28453u;
    }

    @Override // io.sentry.InterfaceC6980N
    /* JADX INFO: renamed from: c */
    public void mo30535c(EnumC7632t1 enumC7632t1) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f28437B.m33360a();
        try {
            int i10 = a.f28459a[enumC7632t1.ordinal()];
            if (i10 == 1) {
                int i11 = this.f28436A - 1;
                this.f28436A = i11;
                if (i11 > 0) {
                    if (interfaceC7411e0M33360a != null) {
                        interfaceC7411e0M33360a.close();
                        return;
                    }
                    return;
                } else {
                    if (i11 < 0) {
                        this.f28436A = 0;
                    }
                    this.f28457y = true;
                }
            } else if (i10 == 2) {
                this.f28457y = true;
            }
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // io.sentry.InterfaceC6980N
    /* JADX INFO: renamed from: d */
    public void mo30536d(EnumC7632t1 enumC7632t1, C7409d4 c7409d4) {
        InterfaceC7411e0 interfaceC7411e0M33360a = this.f28437B.m33360a();
        try {
            if (this.f28456x) {
                this.f28458z = c7409d4.m32090c(AbstractC7669B.m33335a().m33466c());
                this.f28456x = false;
            }
            if (!this.f28458z) {
                this.f28439a.mo30530c(EnumC7422f3.DEBUG, "Profiler was not started due to sampling decision.", new Object[0]);
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                    return;
                }
                return;
            }
            int i10 = a.f28459a[enumC7632t1.ordinal()];
            if (i10 == 1) {
                if (this.f28436A < 0) {
                    this.f28436A = 0;
                }
                this.f28436A++;
            } else if (i10 == 2 && isRunning()) {
                this.f28439a.mo30530c(EnumC7422f3.DEBUG, "Profiler is already running.", new Object[0]);
                if (interfaceC7411e0M33360a != null) {
                    interfaceC7411e0M33360a.close();
                    return;
                }
                return;
            }
            if (!isRunning()) {
                this.f28439a.mo30530c(EnumC7422f3.DEBUG, "Started Profiler.", new Object[0]);
                m31477l();
            }
            if (interfaceC7411e0M33360a != null) {
                interfaceC7411e0M33360a.close();
            }
        } catch (Throwable th) {
            if (interfaceC7411e0M33360a != null) {
                try {
                    interfaceC7411e0M33360a.close();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
            }
            throw th;
        }
    }

    @Override // io.sentry.InterfaceC6980N
    /* JADX INFO: renamed from: e */
    public void mo30537e() {
        this.f28456x = true;
    }

    @Override // io.sentry.InterfaceC6980N
    /* JADX INFO: renamed from: f */
    public C7574x mo30538f() {
        return this.f28452t;
    }

    @Override // io.sentry.InterfaceC6980N
    public boolean isRunning() {
        return this.f28447o;
    }

    @Override // io.sentry.transport.C7662z.b
    /* JADX INFO: renamed from: o */
    public void mo31479o(C7662z c7662z) {
        if (c7662z.m33321A(EnumC7482k.All) || c7662z.m33321A(EnumC7482k.ProfileChunkUi)) {
            this.f28439a.mo30530c(EnumC7422f3.WARNING, "SDK is rate limited. Stopping profiler.", new Object[0]);
            m31478m(false);
        }
    }
}
