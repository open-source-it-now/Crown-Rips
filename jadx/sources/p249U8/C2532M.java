package p249U8;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import p022B9.C0197f;
import p022B9.InterfaceC0199h;
import p449k9.AbstractC7921e;
import p449k9.C7919c;

/* JADX INFO: renamed from: U8.M */
/* JADX INFO: compiled from: r8-map-id-2e31a9bd83731f5329019b7ac058d204e752a3c02438e3e67b0ebaec9a8f4b73 */
/* JADX INFO: loaded from: classes3.dex */
public final class C2532M implements InterfaceC2530K {

    /* JADX INFO: renamed from: b */
    private final Map f9044b;

    /* JADX INFO: renamed from: c */
    private final C0197f f9045c;

    /* JADX INFO: renamed from: d */
    private final InterfaceC0199h f9046d;

    public C2532M(Map states) {
        Intrinsics.checkNotNullParameter(states, "states");
        this.f9044b = states;
        C0197f c0197f = new C0197f("Java nullability annotation states");
        this.f9045c = c0197f;
        InterfaceC0199h interfaceC0199hMo772i = c0197f.mo772i(new C2531L(this));
        Intrinsics.checkNotNullExpressionValue(interfaceC0199hMo772i, "createMemoizedFunctionWithNullableValues(...)");
        this.f9046d = interfaceC0199hMo772i;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* JADX INFO: renamed from: c */
    public static final Object m9844c(C2532M c2532m, C7919c c7919c) {
        Intrinsics.m34619d(c7919c);
        return AbstractC7921e.m34171a(c7919c, c2532m.f9044b);
    }

    @Override // p249U8.InterfaceC2530K
    /* JADX INFO: renamed from: a */
    public Object mo9841a(C7919c fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return this.f9046d.invoke(fqName);
    }
}
