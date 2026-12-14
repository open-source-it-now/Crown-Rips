package p516q0;

import kotlin.jvm.internal.Intrinsics;
import p565u0.InterfaceC9094h;

/* JADX INFO: renamed from: q0.e */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8663e implements InterfaceC9094h.c {

    /* JADX INFO: renamed from: a */
    private final InterfaceC9094h.c f32552a;

    /* JADX INFO: renamed from: b */
    private final C8661c f32553b;

    public C8663e(InterfaceC9094h.c delegate, C8661c autoCloser) {
        Intrinsics.checkNotNullParameter(delegate, "delegate");
        Intrinsics.checkNotNullParameter(autoCloser, "autoCloser");
        this.f32552a = delegate;
        this.f32553b = autoCloser;
    }

    @Override // p565u0.InterfaceC9094h.c
    /* JADX INFO: renamed from: b, reason: merged with bridge method [inline-methods] */
    public C8662d mo17863a(InterfaceC9094h.b configuration) {
        Intrinsics.checkNotNullParameter(configuration, "configuration");
        return new C8662d(this.f32552a.mo17863a(configuration), this.f32553b);
    }
}
