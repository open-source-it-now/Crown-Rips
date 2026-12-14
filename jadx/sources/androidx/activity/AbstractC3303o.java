package androidx.activity;

import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* JADX INFO: renamed from: androidx.activity.o */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public abstract class AbstractC3303o {

    /* JADX INFO: renamed from: a */
    private boolean f11647a;

    /* JADX INFO: renamed from: b */
    private final CopyOnWriteArrayList f11648b = new CopyOnWriteArrayList();

    /* JADX INFO: renamed from: c */
    private Function0 f11649c;

    public AbstractC3303o(boolean z10) {
        this.f11647a = z10;
    }

    /* JADX INFO: renamed from: a */
    public final void m12700a(InterfaceC3291c cancellable) {
        Intrinsics.checkNotNullParameter(cancellable, "cancellable");
        this.f11648b.add(cancellable);
    }

    /* JADX INFO: renamed from: b */
    public final Function0 m12701b() {
        return this.f11649c;
    }

    /* JADX INFO: renamed from: d */
    public abstract void mo12703d();

    /* JADX INFO: renamed from: e */
    public void m12704e(C3290b backEvent) {
        Intrinsics.checkNotNullParameter(backEvent, "backEvent");
    }

    /* JADX INFO: renamed from: f */
    public void m12705f(C3290b backEvent) {
        Intrinsics.checkNotNullParameter(backEvent, "backEvent");
    }

    /* JADX INFO: renamed from: g */
    public final boolean m12706g() {
        return this.f11647a;
    }

    /* JADX INFO: renamed from: h */
    public final void m12707h() {
        Iterator it = this.f11648b.iterator();
        while (it.hasNext()) {
            ((InterfaceC3291c) it.next()).cancel();
        }
    }

    /* JADX INFO: renamed from: i */
    public final void m12708i(InterfaceC3291c cancellable) {
        Intrinsics.checkNotNullParameter(cancellable, "cancellable");
        this.f11648b.remove(cancellable);
    }

    /* JADX INFO: renamed from: j */
    public final void m12709j(boolean z10) {
        this.f11647a = z10;
        Function0 function0 = this.f11649c;
        if (function0 != null) {
            function0.invoke();
        }
    }

    /* JADX INFO: renamed from: k */
    public final void m12710k(Function0 function0) {
        this.f11649c = function0;
    }

    /* JADX INFO: renamed from: c */
    public void m12702c() {
    }
}
