package p518q2;

import kotlin.jvm.internal.Intrinsics;
import p051E2.InterfaceC0510a;
import p442k2.InterfaceC7838d;

/* JADX INFO: renamed from: q2.a */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public final class C8714a implements InterfaceC7838d {

    /* JADX INFO: renamed from: a */
    private final InterfaceC0510a f32688a;

    public C8714a(InterfaceC0510a animatedDrawableBackend) {
        Intrinsics.checkNotNullParameter(animatedDrawableBackend, "animatedDrawableBackend");
        this.f32688a = animatedDrawableBackend;
    }

    @Override // p442k2.InterfaceC7838d
    /* JADX INFO: renamed from: a */
    public int mo34034a() {
        return this.f32688a.mo2034a();
    }

    @Override // p442k2.InterfaceC7838d
    /* JADX INFO: renamed from: b */
    public int mo34035b() {
        return this.f32688a.mo2035b();
    }

    @Override // p442k2.InterfaceC7838d
    /* JADX INFO: renamed from: h */
    public int mo34036h() {
        return this.f32688a.getHeight();
    }

    @Override // p442k2.InterfaceC7838d
    /* JADX INFO: renamed from: i */
    public int mo34037i() {
        return this.f32688a.mo2037d();
    }

    @Override // p442k2.InterfaceC7838d
    /* JADX INFO: renamed from: j */
    public int mo34038j(int i10) {
        return this.f32688a.mo2039f(i10);
    }

    @Override // p442k2.InterfaceC7838d
    /* JADX INFO: renamed from: l */
    public int mo34039l() {
        return this.f32688a.getWidth();
    }
}
