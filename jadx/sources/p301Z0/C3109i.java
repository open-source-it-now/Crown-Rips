package p301Z0;

import java.util.List;
import p253V0.AbstractC2617a;
import p253V0.C2630n;

/* JADX INFO: renamed from: Z0.i */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes.dex */
public class C3109i implements InterfaceC3115o {

    /* JADX INFO: renamed from: a */
    private final C3102b f11110a;

    /* JADX INFO: renamed from: b */
    private final C3102b f11111b;

    public C3109i(C3102b c3102b, C3102b c3102b2) {
        this.f11110a = c3102b;
        this.f11111b = c3102b2;
    }

    @Override // p301Z0.InterfaceC3115o
    /* JADX INFO: renamed from: k */
    public boolean mo12122k() {
        return this.f11110a.mo12122k() && this.f11111b.mo12122k();
    }

    @Override // p301Z0.InterfaceC3115o
    /* JADX INFO: renamed from: l */
    public AbstractC2617a mo12123l() {
        return new C2630n(this.f11110a.mo12123l(), this.f11111b.mo12123l());
    }

    @Override // p301Z0.InterfaceC3115o
    /* JADX INFO: renamed from: m */
    public List mo12124m() {
        throw new UnsupportedOperationException("Cannot call getKeyframes on AnimatableSplitDimensionPathValue.");
    }
}
