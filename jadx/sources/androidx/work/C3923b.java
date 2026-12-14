package androidx.work;

import com.google.android.gms.common.api.Api;
import java.util.concurrent.Executor;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import p073G0.C0761a;

/* JADX INFO: renamed from: androidx.work.b */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C3923b {

    /* JADX INFO: renamed from: a */
    final Executor f16031a;

    /* JADX INFO: renamed from: b */
    final Executor f16032b;

    /* JADX INFO: renamed from: c */
    final AbstractC3966z f16033c;

    /* JADX INFO: renamed from: d */
    final AbstractC3952l f16034d;

    /* JADX INFO: renamed from: e */
    final InterfaceC3961u f16035e;

    /* JADX INFO: renamed from: f */
    final String f16036f;

    /* JADX INFO: renamed from: g */
    final int f16037g;

    /* JADX INFO: renamed from: h */
    final int f16038h;

    /* JADX INFO: renamed from: i */
    final int f16039i;

    /* JADX INFO: renamed from: j */
    final int f16040j;

    /* JADX INFO: renamed from: k */
    private final boolean f16041k;

    /* JADX INFO: renamed from: androidx.work.b$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    class a implements ThreadFactory {

        /* JADX INFO: renamed from: a */
        private final AtomicInteger f16042a = new AtomicInteger(0);

        /* JADX INFO: renamed from: b */
        final /* synthetic */ boolean f16043b;

        a(boolean z10) {
            this.f16043b = z10;
        }

        @Override // java.util.concurrent.ThreadFactory
        public Thread newThread(Runnable runnable) {
            return new Thread(runnable, (this.f16043b ? "WM.task-" : "androidx.work-") + this.f16042a.incrementAndGet());
        }
    }

    /* JADX INFO: renamed from: androidx.work.b$b */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class b {

        /* JADX INFO: renamed from: a */
        Executor f16045a;

        /* JADX INFO: renamed from: b */
        AbstractC3966z f16046b;

        /* JADX INFO: renamed from: c */
        AbstractC3952l f16047c;

        /* JADX INFO: renamed from: d */
        Executor f16048d;

        /* JADX INFO: renamed from: e */
        InterfaceC3961u f16049e;

        /* JADX INFO: renamed from: f */
        String f16050f;

        /* JADX INFO: renamed from: g */
        int f16051g = 4;

        /* JADX INFO: renamed from: h */
        int f16052h = 0;

        /* JADX INFO: renamed from: i */
        int f16053i = Api.BaseClientBuilder.API_PRIORITY_OTHER;

        /* JADX INFO: renamed from: j */
        int f16054j = 20;

        /* JADX INFO: renamed from: a */
        public C3923b m17808a() {
            return new C3923b(this);
        }
    }

    C3923b(b bVar) {
        Executor executor = bVar.f16045a;
        if (executor == null) {
            this.f16031a = m17795a(false);
        } else {
            this.f16031a = executor;
        }
        Executor executor2 = bVar.f16048d;
        if (executor2 == null) {
            this.f16041k = true;
            this.f16032b = m17795a(true);
        } else {
            this.f16041k = false;
            this.f16032b = executor2;
        }
        AbstractC3966z abstractC3966z = bVar.f16046b;
        if (abstractC3966z == null) {
            this.f16033c = AbstractC3966z.m18013c();
        } else {
            this.f16033c = abstractC3966z;
        }
        AbstractC3952l abstractC3952l = bVar.f16047c;
        if (abstractC3952l == null) {
            this.f16034d = AbstractC3952l.m17981c();
        } else {
            this.f16034d = abstractC3952l;
        }
        InterfaceC3961u interfaceC3961u = bVar.f16049e;
        if (interfaceC3961u == null) {
            this.f16035e = new C0761a();
        } else {
            this.f16035e = interfaceC3961u;
        }
        this.f16037g = bVar.f16051g;
        this.f16038h = bVar.f16052h;
        this.f16039i = bVar.f16053i;
        this.f16040j = bVar.f16054j;
        this.f16036f = bVar.f16050f;
    }

    /* JADX INFO: renamed from: a */
    private Executor m17795a(boolean z10) {
        return Executors.newFixedThreadPool(Math.max(2, Math.min(Runtime.getRuntime().availableProcessors() - 1, 4)), m17796b(z10));
    }

    /* JADX INFO: renamed from: b */
    private ThreadFactory m17796b(boolean z10) {
        return new a(z10);
    }

    /* JADX INFO: renamed from: c */
    public String m17797c() {
        return this.f16036f;
    }

    /* JADX INFO: renamed from: d */
    public InterfaceC3950j m17798d() {
        return null;
    }

    /* JADX INFO: renamed from: e */
    public Executor m17799e() {
        return this.f16031a;
    }

    /* JADX INFO: renamed from: f */
    public AbstractC3952l m17800f() {
        return this.f16034d;
    }

    /* JADX INFO: renamed from: g */
    public int m17801g() {
        return this.f16039i;
    }

    /* JADX INFO: renamed from: h */
    public int m17802h() {
        return this.f16040j;
    }

    /* JADX INFO: renamed from: i */
    public int m17803i() {
        return this.f16038h;
    }

    /* JADX INFO: renamed from: j */
    public int m17804j() {
        return this.f16037g;
    }

    /* JADX INFO: renamed from: k */
    public InterfaceC3961u m17805k() {
        return this.f16035e;
    }

    /* JADX INFO: renamed from: l */
    public Executor m17806l() {
        return this.f16032b;
    }

    /* JADX INFO: renamed from: m */
    public AbstractC3966z m17807m() {
        return this.f16033c;
    }
}
