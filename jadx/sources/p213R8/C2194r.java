package p213R8;

import kotlin.jvm.internal.Intrinsics;
import p336b9.InterfaceC4020h;
import p336b9.InterfaceC4036x;
import p449k9.C7922f;

/* JADX INFO: renamed from: R8.r */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2194r extends AbstractC2184h implements InterfaceC4020h {

    /* JADX INFO: renamed from: c */
    private final Class f7390c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2194r(C7922f c7922f, Class klass) {
        super(c7922f, null);
        Intrinsics.checkNotNullParameter(klass, "klass");
        this.f7390c = klass;
    }

    @Override // p336b9.InterfaceC4020h
    /* JADX INFO: renamed from: c */
    public InterfaceC4036x mo8333c() {
        return AbstractC2173E.f7343a.m8243a(this.f7390c);
    }
}
