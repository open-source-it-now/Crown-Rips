package p106I9;

import kotlin.jvm.internal.Intrinsics;
import p034C9.AbstractC0367S;
import p046D9.InterfaceC0471e;
import p141L8.InterfaceC1410m0;

/* JADX INFO: renamed from: I9.d */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
final class C1003d {

    /* JADX INFO: renamed from: a */
    private final InterfaceC1410m0 f3267a;

    /* JADX INFO: renamed from: b */
    private final AbstractC0367S f3268b;

    /* JADX INFO: renamed from: c */
    private final AbstractC0367S f3269c;

    public C1003d(InterfaceC1410m0 typeParameter, AbstractC0367S inProjection, AbstractC0367S outProjection) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        Intrinsics.checkNotNullParameter(inProjection, "inProjection");
        Intrinsics.checkNotNullParameter(outProjection, "outProjection");
        this.f3267a = typeParameter;
        this.f3268b = inProjection;
        this.f3269c = outProjection;
    }

    /* JADX INFO: renamed from: a */
    public final AbstractC0367S m3858a() {
        return this.f3268b;
    }

    /* JADX INFO: renamed from: b */
    public final AbstractC0367S m3859b() {
        return this.f3269c;
    }

    /* JADX INFO: renamed from: c */
    public final InterfaceC1410m0 m3860c() {
        return this.f3267a;
    }

    /* JADX INFO: renamed from: d */
    public final boolean m3861d() {
        return InterfaceC0471e.f1558a.mo1862b(this.f3268b, this.f3269c);
    }
}
