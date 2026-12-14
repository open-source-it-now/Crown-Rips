package p190P9;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* JADX INFO: renamed from: P9.C */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public class C1932C {

    /* JADX INFO: renamed from: b */
    private static final /* synthetic */ AtomicIntegerFieldUpdater f6891b = AtomicIntegerFieldUpdater.newUpdater(C1932C.class, "_handled$volatile");
    private volatile /* synthetic */ int _handled$volatile;

    /* JADX INFO: renamed from: a */
    public final Throwable f6892a;

    public C1932C(Throwable th, boolean z10) {
        this.f6892a = th;
        this._handled$volatile = z10 ? 1 : 0;
    }

    /* JADX INFO: renamed from: a */
    public final boolean m7495a() {
        return f6891b.get(this) == 1;
    }

    /* JADX INFO: renamed from: c */
    public final boolean m7496c() {
        return f6891b.compareAndSet(this, 0, 1);
    }

    public String toString() {
        return AbstractC1965T.m7664a(this) + '[' + this.f6892a + ']';
    }

    public /* synthetic */ C1932C(Throwable th, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(th, (i10 & 2) != 0 ? false : z10);
    }
}
