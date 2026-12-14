package androidx.lifecycle;

import android.os.Handler;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.lifecycle.E */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3723E {

    /* JADX INFO: renamed from: a */
    private final C3754o f14853a;

    /* JADX INFO: renamed from: b */
    private final Handler f14854b;

    /* JADX INFO: renamed from: c */
    private a f14855c;

    /* JADX INFO: renamed from: androidx.lifecycle.E$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a implements Runnable {

        /* JADX INFO: renamed from: a */
        private final C3754o f14856a;

        /* JADX INFO: renamed from: b */
        private final AbstractC3745f.a f14857b;

        /* JADX INFO: renamed from: c */
        private boolean f14858c;

        public a(C3754o registry, AbstractC3745f.a event) {
            Intrinsics.checkNotNullParameter(registry, "registry");
            Intrinsics.checkNotNullParameter(event, "event");
            this.f14856a = registry;
            this.f14857b = event;
        }

        @Override // java.lang.Runnable
        public void run() {
            if (this.f14858c) {
                return;
            }
            this.f14856a.m16284i(this.f14857b);
            this.f14858c = true;
        }
    }

    public C3723E(InterfaceC3752m provider) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        this.f14853a = new C3754o(provider);
        this.f14854b = new Handler();
    }

    /* JADX INFO: renamed from: f */
    private final void m16179f(AbstractC3745f.a aVar) {
        a aVar2 = this.f14855c;
        if (aVar2 != null) {
            aVar2.run();
        }
        a aVar3 = new a(this.f14853a, aVar);
        this.f14855c = aVar3;
        Handler handler = this.f14854b;
        Intrinsics.m34619d(aVar3);
        handler.postAtFrontOfQueue(aVar3);
    }

    /* JADX INFO: renamed from: a */
    public AbstractC3745f m16180a() {
        return this.f14853a;
    }

    /* JADX INFO: renamed from: b */
    public void m16181b() {
        m16179f(AbstractC3745f.a.ON_START);
    }

    /* JADX INFO: renamed from: c */
    public void m16182c() {
        m16179f(AbstractC3745f.a.ON_CREATE);
    }

    /* JADX INFO: renamed from: d */
    public void m16183d() {
        m16179f(AbstractC3745f.a.ON_STOP);
        m16179f(AbstractC3745f.a.ON_DESTROY);
    }

    /* JADX INFO: renamed from: e */
    public void m16184e() {
        m16179f(AbstractC3745f.a.ON_START);
    }
}
