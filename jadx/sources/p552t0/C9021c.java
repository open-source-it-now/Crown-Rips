package p552t0;

import android.os.Bundle;
import androidx.lifecycle.AbstractC3745f;
import androidx.savedstate.C3874a;
import androidx.savedstate.Recreator;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: t0.c */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C9021c {

    /* JADX INFO: renamed from: d */
    public static final a f33842d = new a(null);

    /* JADX INFO: renamed from: a */
    private final InterfaceC9022d f33843a;

    /* JADX INFO: renamed from: b */
    private final C3874a f33844b;

    /* JADX INFO: renamed from: c */
    private boolean f33845c;

    /* JADX INFO: renamed from: t0.c$a */
    /* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
    public static final class a {
        public /* synthetic */ a(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX INFO: renamed from: a */
        public final C9021c m38668a(InterfaceC9022d owner) {
            Intrinsics.checkNotNullParameter(owner, "owner");
            return new C9021c(owner, null);
        }

        private a() {
        }
    }

    public /* synthetic */ C9021c(InterfaceC9022d interfaceC9022d, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC9022d);
    }

    /* JADX INFO: renamed from: a */
    public static final C9021c m38663a(InterfaceC9022d interfaceC9022d) {
        return f33842d.m38668a(interfaceC9022d);
    }

    /* JADX INFO: renamed from: b */
    public final C3874a m38664b() {
        return this.f33844b;
    }

    /* JADX INFO: renamed from: c */
    public final void m38665c() {
        AbstractC3745f lifecycle = this.f33843a.getLifecycle();
        if (lifecycle.mo16259b() != AbstractC3745f.b.INITIALIZED) {
            throw new IllegalStateException("Restarter must be created only during owner's initialization stage");
        }
        lifecycle.mo16258a(new Recreator(this.f33843a));
        this.f33844b.m17451e(lifecycle);
        this.f33845c = true;
    }

    /* JADX INFO: renamed from: d */
    public final void m38666d(Bundle bundle) {
        if (!this.f33845c) {
            m38665c();
        }
        AbstractC3745f lifecycle = this.f33843a.getLifecycle();
        if (!lifecycle.mo16259b().m16270b(AbstractC3745f.b.STARTED)) {
            this.f33844b.m17452f(bundle);
            return;
        }
        throw new IllegalStateException(("performRestore cannot be called when owner is " + lifecycle.mo16259b()).toString());
    }

    /* JADX INFO: renamed from: e */
    public final void m38667e(Bundle outBundle) {
        Intrinsics.checkNotNullParameter(outBundle, "outBundle");
        this.f33844b.m17453g(outBundle);
    }

    private C9021c(InterfaceC9022d interfaceC9022d) {
        this.f33843a = interfaceC9022d;
        this.f33844b = new C3874a();
    }
}
